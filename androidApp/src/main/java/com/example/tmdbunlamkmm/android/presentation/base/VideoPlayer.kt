package com.example.tmdbunlamkmm.android.presentation.base


import android.net.Uri
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.aspectRatio
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView


//TODO Se usa para reproducir MP4, MPEG , etc
@Composable
fun VideoPlayer(trailerUrl: String?, modifier: Modifier = Modifier) {
    if (trailerUrl == null) return

    val context = LocalContext.current
    var player: ExoPlayer? by remember { mutableStateOf(null) }

    DisposableEffect(trailerUrl) {
        player = ExoPlayer.Builder(context).build().apply {
            val mediaItem = MediaItem.fromUri(Uri.parse(trailerUrl))
            setMediaItem(mediaItem)
            prepare()
            playWhenReady = false
        }

        onDispose {
            player?.release()
            player = null
        }
    }

    AndroidView(
        factory = {
            PlayerView(it).apply {
                this.player = player
                useController = true
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
    )
}
