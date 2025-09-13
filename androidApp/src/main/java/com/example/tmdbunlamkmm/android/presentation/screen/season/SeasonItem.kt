package com.example.tmdbunlamkmm.android.presentation.screen.season


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tmdbunlamkmm.android.domain.model.Season

@Composable
fun SeasonItem(season: Season, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(Modifier.padding(8.dp)) {
            Text(text = season.name ?: "Season ${season.seasonNumber}")
            Text(text = "Episodes: ${season.episodeCount ?: 0}")
        }
    }
}
