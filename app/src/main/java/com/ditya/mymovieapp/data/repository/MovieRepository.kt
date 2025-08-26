package com.ditya.mymovieapp.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.ditya.mymovieapp.data.local.db.MovieDatabase
import com.ditya.mymovieapp.data.local.entity.MovieEntity
import com.ditya.mymovieapp.data.remote.MovieApi
import com.ditya.mymovieapp.data.remote.MoviesRemoteMediator
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieRepository @Inject constructor(
    private val db: MovieDatabase,
    private val api: MovieApi,
) {
    @OptIn(ExperimentalPagingApi::class)
    fun getPopularMovies(query: String): Flow<PagingData<MovieEntity>> {
        val pagingSourceFactory = { db.movieDao().pagingSource(query) }
        return Pager(
            config = PagingConfig(pageSize = 20),
            remoteMediator = MoviesRemoteMediator(db, api, query),
            pagingSourceFactory = pagingSourceFactory
        ).flow
    }

    suspend fun getMovieById(id: Int): MovieEntity {
        return db.movieDao().getMovieById(id)
    }
}
