package com.ditya.mymovieapp.ui.screen.detail_screen

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.ditya.mymovieapp.data.repository.MovieRepository
import com.ditya.mymovieapp.ui.navigation.Routes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: MovieRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel()
{

    private val movieId: Int = savedStateHandle.toRoute<Routes.DetailScreen>().movieId



    suspend fun getMovieById(id: Int) = repository.getMovieById(id)

    private val _state = MutableStateFlow(DetailState())
    val state = _state.asStateFlow()

    fun onEvent(event: DetailEvent) {
        when (event) {
            is DetailEvent.LoadMovie -> {
                Log.d("DetailViewModel", "movieId: $movieId")
                _state.value = _state.value.copy(isLoading = true)
                try {
                    viewModelScope.launch(Dispatchers.IO) {
                        val movie = getMovieById(movieId)
                        _state.update {
                            it.copy(
                                movie = movie,
                                isLoading = false
                            )

                        }
                    }
                } catch (e: Exception) {
                    _state.update {
                        it.copy(
                            error = e.message,
                            isLoading = false
                        )
                    }
                }
            }
        }
    }

}