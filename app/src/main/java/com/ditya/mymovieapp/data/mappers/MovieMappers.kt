package com.ditya.mymovieapp.data.mappers

import com.ditya.mymovieapp.data.local.entity.MovieEntity
import com.ditya.mymovieapp.data.remote.MovieDto

fun MovieDto.toMovieEntity(): MovieEntity {
    return MovieEntity(
        adult = adult,
        backdropPath = backdrop_path,
        id = id,
        originalLanguage = original_language,
        originalTitle = original_title,
        overview = overview,
        popularity = popularity,
        posterPath = poster_path,
        releaseDate = release_date,
        title = title,
        video = video,
        voteAverage = vote_average,
        voteCount = vote_count
    )
}