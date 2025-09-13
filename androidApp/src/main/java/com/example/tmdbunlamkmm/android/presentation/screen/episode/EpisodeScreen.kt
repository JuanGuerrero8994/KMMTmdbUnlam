package com.example.tmdbunlamkmm.android.presentation.screen.episode
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.tmdbunlamkmm.android.domain.model.Episode

@Composable
fun SeasonDetailView(episodes: List<Episode>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        items(episodes) { episode ->
            EpisodeItem(episode)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun EpisodeItem(episode: Episode) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            // Imagen del episodio
            AsyncImage(
                model = episode.stillPath,
                contentDescription = episode.name,
                modifier = Modifier
                    .width(120.dp)
                    .height(70.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Info del episodio
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(text = "Episode ${episode.episodeNumber}: ${episode.name}")
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = episode.overview,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 3
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Air Date: ${episode.airDate}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}


//TVShow Top Rated -> TVShowDetail -> Seasons -> SeasonDetail -> Episodes