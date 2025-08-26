package com.ditya.mymovieapp.data.remote

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.ditya.mymovieapp.data.local.db.MovieDatabase
import com.ditya.mymovieapp.data.local.entity.MovieEntity
import com.ditya.mymovieapp.data.local.entity.RemoteKeysEntity
import com.ditya.mymovieapp.data.mappers.toMovieEntity
import javax.inject.Inject

@OptIn(ExperimentalPagingApi::class)
class MoviesRemoteMediator @Inject constructor(
    private val database : MovieDatabase,
    private val api : MovieApi,
    private val query: String
) : RemoteMediator<Int, MovieEntity>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, MovieEntity>
    ): MediatorResult {
        try {
            val page = when (loadType) {
                LoadType.REFRESH -> 1
                LoadType.PREPEND -> {
                    val remoteKeys = getRemoteKeyForFirstItem(state)
                    val prevKey = remoteKeys?.prevKey ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)
                    prevKey
                }
                LoadType.APPEND -> {
                    val remoteKeys = getRemoteKeyForLastItem(state)
                    val nextKey = remoteKeys?.nextKey ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)
                    nextKey
                }
            }

            val response = if (query.isBlank()) {
                api.getPopularMovies(page)
            } else {
                api.searchMovies(query, page)
            }
            val movies = response.results.map { it.toMovieEntity() }

            val endOfPage = response.page == response.total_pages

            database.withTransaction {
                if (loadType == LoadType.REFRESH){
                    database.remoteKeysDao().clearRemoteKeys()
                    database.movieDao().clearAll()
                }

                val keys = movies.map {
                    RemoteKeysEntity(
                        movieId = it.id,
                        prevKey = if (page == 1) null else page - 1,
                        nextKey = if (endOfPage) null else page + 1
                    )
                }

                database.remoteKeysDao().upsertAll(keys)
                database.movieDao().upsertAll(movies)
            }

            Log.d("MoviesRemoteMediator", "Loaded ${movies.size} movies")
            Log.d("MoviesRemoteMediator", "Page: $page")
            Log.d("MoviesRemoteMediator", "End of page: $endOfPage")

            return MediatorResult.Success(endOfPaginationReached = endOfPage)

        } catch (e: Exception){
            return MediatorResult.Error(e)
        }
    }

    private suspend fun getRemoteKeyForLastItem(state: PagingState<Int, MovieEntity>): RemoteKeysEntity? {
        return state.pages.lastOrNull()?.data?.lastOrNull()?.let { movie ->
            database.remoteKeysDao().remoteKeysByMovieId(movie.id)
        }
    }

    private suspend fun getRemoteKeyForFirstItem(state: PagingState<Int, MovieEntity>): RemoteKeysEntity? {
        return state.pages.firstOrNull()?.data?.firstOrNull()?.let { movie ->
            database.remoteKeysDao().remoteKeysByMovieId(movie.id)
        }
    }

}