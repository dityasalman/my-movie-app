package com.ditya.mymovieapp.ui.screen.main_screen

import androidx.paging.PagingData
import com.ditya.mymovieapp.data.local.entity.MovieEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

data class MainState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val query: String = "",
    val movies: Flow<PagingData<MovieEntity>> = emptyFlow()
)
