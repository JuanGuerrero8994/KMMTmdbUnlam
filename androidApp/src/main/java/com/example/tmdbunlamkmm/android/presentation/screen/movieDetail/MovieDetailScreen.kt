package com.example.tmdbunlamkmm.android.presentation.screen.movieDetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import com.example.tmdbunlamkmm.android.data.core.Resource
import com.example.tmdbunlamkmm.android.domain.model.Movie
import com.example.tmdbunlamkmm.android.presentation.base.LoadingType
import com.example.tmdbunlamkmm.android.presentation.base.ResourceStateHandler
import com.example.tmdbunlamkmm.android.presentation.components.movieDetail.MovieDetailView
import com.example.tmdbunlamkmm.android.presentation.screen.movie.MovieViewModel



@Composable
fun MovieDetailScreen(
    movieId: Int,
    movieViewModel: MovieViewModel,
    navController: NavController
) {
    val movieDetailState by movieViewModel.movieDetailState.collectAsState()
    val movieCastState by movieViewModel.movieCastState.collectAsState()
    val movieSimilarState by movieViewModel.moviesSimilarState.collectAsState()


    LaunchedEffect(Unit) {
        movieViewModel.fetchMovieDetail(movieId)
        movieViewModel.fetchMovieCast(movieId)
        movieViewModel.fetchMovieSimilar(movieId)
    }

    ResourceStateHandler(
        resource = movieDetailState,
        loadingType = LoadingType.Detail,
        successContent = { movie ->
            ResourceStateHandler(
                resource = movieCastState,
                loadingType = LoadingType.Detail,
                successContent = { cast ->
                    ResourceStateHandler(
                        resource = movieSimilarState,
                        loadingType = LoadingType.Detail,
                        successContent = { similarMovies ->
                            MovieDetailView(
                                movie = movie,
                                cast = cast,
                                movieSimilar = similarMovies,
                                navController = navController
                            )
                        }
                    )
                }
            )
        }
    )
}