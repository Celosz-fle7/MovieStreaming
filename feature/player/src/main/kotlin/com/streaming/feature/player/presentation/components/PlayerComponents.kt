package com.streaming.feature.player.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PlayerSurface(contentId: String = "") {
    Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
        Text(text = "Surface: $contentId", modifier = Modifier.align(androidx.compose.ui.Alignment.Center))
    }
}

@Composable
fun PlayerControls(playing: Boolean, onTogglePlay: () -> Unit = {}) {
    Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Button(onClick = onTogglePlay) { Text(if (playing) "Pause" else "Play") }
    }
}

@Composable
fun PlayerProgress(positionMs: Long, durationMs: Long) {
    LinearProgressIndicator(
        progress = (positionMs.toFloat() / durationMs.coerceAtLeast(1L)).coerceIn(0f, 1f),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun AudioSelector(tracks: List<String> = listOf("Default"), onSelect: (String) -> Unit = {}) {
    Column { tracks.forEach { TextButton(onClick = { onSelect(it) }) { Text(it) } } }
}

@Composable
fun SubtitleSelector(tracks: List<String> = listOf("Off"), onSelect: (String) -> Unit = {}) {
    Column { tracks.forEach { TextButton(onClick = { onSelect(it) }) { Text(it) } } }
}

@Composable
fun QualitySelector(qualities: List<String> = listOf("auto", "1080p", "720p"), onSelect: (String) -> Unit = {}) {
    Column { qualities.forEach { TextButton(onClick = { onSelect(it) }) { Text(it) } } }
}

@Composable
fun PlaybackError(message: String, onRetry: () -> Unit = {}) {
    Column { Text(message); Button(onClick = onRetry) { Text("Retry") } }
}

@Composable
fun NextEpisodeOverlay(episodeTitle: String = "Next Episode", onPlay: () -> Unit = {}) {
    Column { Text(episodeTitle); Button(onClick = onPlay) { Text("Play Next") } }
}
