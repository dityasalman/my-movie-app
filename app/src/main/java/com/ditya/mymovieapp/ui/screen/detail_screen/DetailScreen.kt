package com.ditya.mymovieapp.ui.screen.detail_screen

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage

@Composable
fun DetailScreen(
    viewModel: DetailViewModel = hiltViewModel()
){
    val state = viewModel.state.collectAsState()
    val onEvent = viewModel::onEvent

    onEvent(DetailEvent.LoadMovie)



    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            item {
                AsyncImage(
                    model = "https://image.tmdb.org/t/p/w500${state.value.movie?.posterPath}",
                    contentDescription = state.value.movie?.title,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Text(
                    state.value.movie!!.title
                )
            }

            item {
                Text(
                    state.value.movie!!.overview
                )
            }
        }
    }
}