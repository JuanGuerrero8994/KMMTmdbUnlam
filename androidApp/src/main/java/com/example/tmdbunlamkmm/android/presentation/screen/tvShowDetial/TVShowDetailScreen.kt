package com.example.tmdbunlamkmm.android.presentation.screen.tvShowDetial

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.tmdbunlamkmm.android.domain.model.TVShowDetail
import com.example.tmdbunlamkmm.android.presentation.navigation.TVShowRoutes
import com.example.tmdbunlamkmm.android.presentation.screen.season.SeasonItem

@Composable
fun TVShowDetailView(tvShow: TVShowDetail, navController: NavController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Poster
        item {
            AsyncImage(
                model = tvShow.posterPath,
                contentDescription = tvShow.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Title
        item {
            Text(
                text = tvShow.name,
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Overview
        item {
            Text(
                text = tvShow.overview,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Seasons Title
        item {
            Text(
                text = "Seasons",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Seasons list
        items(tvShow.seasons) { season ->
            SeasonItem(season = season) {
                navController.navigate(
                    TVShowRoutes.seasonDetail(tvShow.id, season.seasonNumber)
                )
            }
        }
    }
}
