package com.ditya.mymovieapp.ui.screen.main_screen

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.ditya.mymovieapp.data.local.entity.MovieEntity
import com.ditya.mymovieapp.data.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _state = MutableStateFlow(MainState())
    val state = _state.asStateFlow()

    private val _movies = MutableStateFlow<PagingData<MovieEntity>>(PagingData.empty())
    val movies = _movies.asStateFlow()

    private var currentSearchJob: Job? = null

    fun onEvent(event: MainEvent) {
        when (event) {
            is MainEvent.loadMovies -> TODO()
            is MainEvent.retry -> TODO()
            is MainEvent.refresh -> TODO()
            is MainEvent.Search -> {
                _state.update { it.copy(query = event.query) }
                searchMovies(event.query)
                Log.d("MainViewModel", "Search event triggered with query: ${event.query}")
            }

        }
    }

    private fun searchMovies(query: String) {
        currentSearchJob?.cancel()
        currentSearchJob = viewModelScope.launch {
            val flow = repository.getPopularMovies(query)

            flow.cachedIn(viewModelScope).collect { pagingData ->
                _movies.value = pagingData
            }
        }
    }

    init {
        searchMovies("") // load initial data
    }

}