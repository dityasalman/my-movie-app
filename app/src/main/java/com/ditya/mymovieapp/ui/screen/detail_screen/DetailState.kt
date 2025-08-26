package com.ditya.mymovieapp.ui.screen.detail_screen

import com.ditya.mymovieapp.data.local.entity.MovieEntity

data class DetailState(
    val movie: MovieEntity? = MovieEntity(),
    val isLoading: Boolean = false,
    val error: String? = null
)
