package com.ditya.mymovieapp.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.ditya.mymovieapp.data.local.entity.MovieEntity

@Dao
interface MovieDao {

    @Upsert
    fun upsertAll(movies: List<MovieEntity>)

    @Query("SELECT * FROM movies WHERE title LIKE '%' || :query || '%' ORDER BY id ASC")
    fun pagingSource(query: String): PagingSource<Int, MovieEntity>

    @Query("DELETE FROM movies")
    fun clearAll()

    @Query("SELECT * FROM movies WHERE id = :id")
    fun getMovieById(id: Int): MovieEntity


}