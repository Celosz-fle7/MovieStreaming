package com.streaming.feature.settings.presentation.player.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun PlaybackSpeedSettings(value: String = "") {
    Text(text = "PlaybackSpeedSettings" + if (value.isNotBlank()) ": $value" else "")
}
