package com.streaming.feature.player.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.AppIconButton
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun PlayerScreen(contentId: String = "sample-1", onBack: () -> Unit = {}) {
    val viewModel = remember { PlayerViewModel() }
    val state by viewModel.state.collectAsState()
    var showQuality by remember { mutableStateOf(false) }
    var showSubtitle by remember { mutableStateOf(false) }
    LaunchedEffect(contentId) { viewModel.dispatch(PlayerIntent.Start(contentId)) }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "Video Surface Placeholder", color = Color.White)
        }
        if (state.controlsVisible) {
            Column(modifier = Modifier.fillMaxSize().padding(Spacing.lg), verticalArrangement = Arrangement.SpaceBetween) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onBack) { Text("Close", color = Color.White) }
                }
                Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                    LinearProgressIndicator(
                        progress = (state.positionMs.toFloat() / state.durationMs.coerceAtLeast(1L)).coerceIn(0f, 1f),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AppIconButton(
                            icon = if (state.playing) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = "Play/Pause",
                            onClick = { viewModel.dispatch(if (state.playing) PlayerIntent.Pause else PlayerIntent.Play) }
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                            TextButton(onClick = { showQuality = true }) { Text("Quality: ${state.quality}", color = Color.White) }
                            TextButton(onClick = { showSubtitle = true }) { Text("Subtitle: ${state.subtitle}", color = Color.White) }
                            AppIconButton(icon = Icons.Filled.SkipNext, contentDescription = "Next", onClick = { viewModel.dispatch(PlayerIntent.NextEpisode) })
                        }
                    }
                }
            }
        }
        if (showQuality) {
            AlertDialog(
                onDismissRequest = { showQuality = false },
                title = { Text("Quality") },
                text = { Column { listOf("auto", "1080p", "720p", "480p").forEach { q ->
                    TextButton(onClick = { viewModel.dispatch(PlayerIntent.SelectQuality(q)); showQuality = false }) { Text(q) }
                } } },
                confirmButton = { TextButton(onClick = { showQuality = false }) { Text("Close") } }
            )
        }
        if (showSubtitle) {
            AlertDialog(
                onDismissRequest = { showSubtitle = false },
                title = { Text("Subtitle") },
                text = { Column { listOf("Off", "Indonesian", "English").forEach { s ->
                    TextButton(onClick = { viewModel.dispatch(PlayerIntent.SelectSubtitle(s)); showSubtitle = false }) { Text(s) }
                } } },
                confirmButton = { TextButton(onClick = { showSubtitle = false }) { Text("Close") } }
            )
        }
    }
}
