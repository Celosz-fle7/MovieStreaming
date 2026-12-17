package com.streaming.feature.player.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.feature.player.presentation.components.AudioSelector
import com.streaming.feature.player.presentation.components.NextEpisodeOverlay
import com.streaming.feature.player.presentation.components.PlaybackError
import com.streaming.feature.player.presentation.components.PlayerControls
import com.streaming.feature.player.presentation.components.PlayerSurface
import com.streaming.feature.player.presentation.components.QualitySelector
import com.streaming.feature.player.presentation.components.SubtitleSelector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerScreen(contentId: String = "sample-1", onBack: () -> Unit = {}) {
    val viewModel = remember { PlayerViewModel() }
    val state by viewModel.state.collectAsState()
    var showQuality by remember { mutableStateOf(false) }
    var showAudio by remember { mutableStateOf(false) }
    var showSubtitle by remember { mutableStateOf(false) }
    var locked by remember { mutableStateOf(false) }
    var showNextEpisode by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(contentId) { viewModel.dispatch(PlayerIntent.Start(contentId)) }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        PlayerSurface(
            contentId = state.contentId.ifBlank { contentId },
            title = "Now Playing",
            onTap = { if (!locked) viewModel.dispatch(PlayerIntent.ToggleControls) }
        )

        if (state.controlsVisible && !locked) {
            PlayerControls(
                title = state.contentId.ifBlank { contentId },
                playing = state.playing,
                positionMs = state.positionMs,
                durationMs = state.durationMs,
                quality = state.quality,
                audioTrack = state.audioTrack,
                subtitle = state.subtitle,
                onBack = onBack,
                onTogglePlay = {
                    viewModel.dispatch(if (state.playing) PlayerIntent.Pause else PlayerIntent.Play)
                },
                onSeekBy = { delta ->
                    viewModel.dispatch(
                        PlayerIntent.Seek((state.positionMs + delta).coerceIn(0L, state.durationMs))
                    )
                },
                onSeekTo = { position ->
                    viewModel.dispatch(PlayerIntent.Seek(position))
                },
                onOpenQuality = { showQuality = true },
                onOpenAudio = { showAudio = true },
                onOpenSubtitle = { showSubtitle = true },
                onNextEpisode = { showNextEpisode = true },
                onLock = { locked = true }
            )
        }

        if (state.error != null) {
            PlaybackError(
                message = state.error ?: "Playback failed",
                onRetry = { viewModel.dispatch(PlayerIntent.Start(contentId)) },
                modifier = Modifier.align(Alignment.Center)
            )
        }

        if (locked) {
            IconButton(
                onClick = { locked = false },
                modifier = Modifier.align(Alignment.TopEnd).padding(Spacing.md)
            ) {
                Icon(Icons.Filled.LockOpen, contentDescription = "Unlock controls", tint = Color.White)
            }
        }

        if (showNextEpisode) {
            NextEpisodeOverlay(
                episodeTitle = "Episode berikutnya",
                onPlay = {
                    showNextEpisode = false
                    viewModel.dispatch(PlayerIntent.NextEpisode)
                },
                onDismiss = { showNextEpisode = false },
                modifier = Modifier.align(Alignment.BottomEnd).padding(Spacing.lg)
            )
        }
    }

    if (showQuality) {
        ModalBottomSheet(
            onDismissRequest = { showQuality = false },
            sheetState = sheetState
        ) {
            Text(
                text = "Quality",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(horizontal = Spacing.xl, vertical = Spacing.xs)
            )
            QualitySelector(
                selected = state.quality,
                onSelect = {
                    viewModel.dispatch(PlayerIntent.SelectQuality(it))
                    showQuality = false
                }
            )
        }
    }

    if (showAudio) {
        ModalBottomSheet(
            onDismissRequest = { showAudio = false },
            sheetState = sheetState
        ) {
            Text(
                text = "Audio Track",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(horizontal = Spacing.xl, vertical = Spacing.xs)
            )
            AudioSelector(
                selected = state.audioTrack,
                onSelect = {
                    viewModel.dispatch(PlayerIntent.SelectAudio(it))
                    showAudio = false
                }
            )
        }
    }

    if (showSubtitle) {
        ModalBottomSheet(
            onDismissRequest = { showSubtitle = false },
            sheetState = sheetState
        ) {
            Text(
                text = "Subtitle",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(horizontal = Spacing.xl, vertical = Spacing.xs)
            )
            SubtitleSelector(
                selected = state.subtitle,
                onSelect = {
                    viewModel.dispatch(PlayerIntent.SelectSubtitle(it))
                    showSubtitle = false
                }
            )
        }
    }
}
