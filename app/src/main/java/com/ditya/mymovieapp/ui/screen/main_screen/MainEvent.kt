package com.ditya.mymovieapp.ui.screen.main_screen

interface MainEvent {
    object loadMovies : MainEvent
    object retry : MainEvent
    object refresh : MainEvent
    data class Search(val query: String) : MainEvent
}