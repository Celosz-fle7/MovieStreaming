package com.streaming.platform.phone.player

import androidx.compose.runtime.Composable
import com.streaming.feature.player.presentation.components.PlayerControls

@Composable
fun PhonePlayerControls(playing: Boolean, onTogglePlay: () -> Unit = {}) {
    PlayerControls(playing = playing, onTogglePlay = onTogglePlay)
}