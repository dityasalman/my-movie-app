package com.ditya.mymovieapp.ui.screen.main_screen

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBarColors
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.ditya.mymovieapp.data.local.entity.MovieEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: MainViewModel,
    navigateToDetail: (Int) -> Unit,
){
    val movies = viewModel.movies.collectAsLazyPagingItems()

    val isLoading = movies.loadState.refresh is LoadState.Loading
    val isEmpty = movies.itemCount == 0


    Scaffold(
        topBar = {
            var query by remember { mutableStateOf("") }
            TopAppBar(
                title = {
                    TextField(
                        value = query,
                        onValueChange = {
                            query = it
                        },
                        label = { Text(text = "Search") },
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                actions = {
                    IconButton(
                        onClick = {
                            viewModel.onEvent(MainEvent.Search(query))
                        }
                    ){
                        Icon(Icons.Default.Search, contentDescription = null)
                    }
                }

            )
        }
    ) { innerPadding ->
        Box (
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                isLoading -> {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                }
                isEmpty -> {
                    Text(
                        text = "No movies found",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                else -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ){

                        items(movies.itemCount) { index ->
                            val movie = movies[index]
                            if (movie != null) {
                                MovieCard(
                                    movie = movie,
                                    onClick = { navigateToDetail(movie.id) }
                                )
                            }
                        }
                    }
                }

            }
        }

    }
}


@Composable
fun MovieCard(
    movie: MovieEntity,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
){
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w500${movie.posterPath}",
            contentDescription = movie.title,
            modifier = modifier
                .fillMaxWidth()
        )
        Text(
            text = movie.title,
            style = MaterialTheme.typography.titleMedium,
            modifier = modifier
                .fillMaxWidth()
        )
    }

}

//@Composable
//fun SearchBar(
//    onClickSearch: (String) -> Unit
//){
//
//    var query by remember { mutableStateOf("") }
//
//    Row {
//        TextField(
//            label = { Text(text = "Search") },
//            value = "",
//            onValueChange = {query = it},
//            modifier = Modifier.fillMaxWidth()
//        )
//        IconButton(
//            onClick = { onClickSearch(query) },
//            modifier = Modifier.padding(8.dp)
//        ) {
//            Icon(Icons.Default.Search, contentDescription = null)
//        }
//    }
//
//}