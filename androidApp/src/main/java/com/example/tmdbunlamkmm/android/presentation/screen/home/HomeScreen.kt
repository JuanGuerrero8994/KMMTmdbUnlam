package com.example.tmdbunlamkmm.android.presentation.screen.home

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.tmdbunlamkmm.android.presentation.screen.movie.MovieScreen
import com.example.tmdbunlamkmm.android.presentation.screen.movie.MovieViewModel
import com.example.tmdbunlamkmm.android.presentation.screen.tvShowTopRated.TVShowViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    movieViewModel: MovieViewModel,
    tvShowViewModel: TVShowViewModel
) {
    MovieScreen(movieViewModel,tvShowViewModel,navController)
}



