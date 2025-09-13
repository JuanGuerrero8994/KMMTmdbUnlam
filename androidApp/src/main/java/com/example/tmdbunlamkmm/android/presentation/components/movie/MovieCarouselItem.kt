package com.example.tmdbunlamkmm.android.presentation.components.movie

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.tmdbunlamkmm.android.domain.model.Movie
import com.example.tmdbunlamkmm.android.presentation.navigation.Destinations

@Composable
fun MovieCarouselItem(movie: Movie, navController: NavController, alpha:Float) {
    Box(
        modifier = Modifier
            .padding(8.dp)
            .alpha(alpha) // Aplicamos la opacidad animada
    ){
        Card(
            modifier = Modifier
                .size(315.dp, 420.dp)
                .align(Alignment.Center)
                .clickable {
                    navigateToMovieDetail(navController, movie)
                }
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(movie.posterUrl)
                    .crossfade(true)
                    .listener(
                        onError = { request, throwable ->
                            Log.e("CoilError", "Error cargando imagen", throwable.throwable)
                        },
                        onSuccess = { _, _ ->
                            Log.d("CoilSuccess", "Imagen cargada con éxito")
                        }
                    )
                    .build(),
                contentDescription = movie.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}


private fun navigateToMovieDetail(navController: NavController ,movie: Movie){
    navController.navigate(Destinations.MovieDetailScreen.createRoute(movie.id)) {
        popUpTo(Destinations.MovieDetailScreen.route) { inclusive = true }
        launchSingleTop = true
    }
}