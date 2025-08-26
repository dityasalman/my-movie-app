package com.ditya.mymovieapp.ui.navigation

import kotlinx.serialization.Serializable

sealed interface Routes {
    @Serializable
    data object MainScreen : Routes

    @Serializable
    data class DetailScreen(val movieId: Int) : Routes
}