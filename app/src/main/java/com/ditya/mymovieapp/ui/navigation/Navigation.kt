package com.ditya.mymovieapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ditya.mymovieapp.ui.screen.detail_screen.DetailScreen
import com.ditya.mymovieapp.ui.screen.detail_screen.DetailViewModel
import com.ditya.mymovieapp.ui.screen.main_screen.MainScreen
import com.ditya.mymovieapp.ui.screen.main_screen.MainViewModel

@Composable
fun Navigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.MainScreen
    ) {
        composable<Routes.MainScreen> {
            val mainViewModel = hiltViewModel<MainViewModel>()
            MainScreen(
                viewModel = mainViewModel,
                navigateToDetail = { movieId ->
                    navController.navigate(Routes.DetailScreen(movieId))
                }
            )
        }
        composable<Routes.DetailScreen> { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId")
            DetailScreen()
        }

    }
}