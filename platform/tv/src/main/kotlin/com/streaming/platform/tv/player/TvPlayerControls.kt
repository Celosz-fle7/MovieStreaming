package com.streaming.platform.tv.player

import androidx.compose.runtime.Composable
import com.streaming.feature.player.presentation.components.PlayerControls

@Composable
fun TvPlayerControls(playing: Boolean, onTogglePlay: () -> Unit = {}) {
    PlayerControls(playing = playing, onTogglePlay = onTogglePlay)
}