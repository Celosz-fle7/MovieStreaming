package com.streaming.feature.settings.presentation.player.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun NextEpisodeSettings(value: String = "") {
    Text(text = "NextEpisodeSettings" + if (value.isNotBlank()) ": $value" else "")
}
