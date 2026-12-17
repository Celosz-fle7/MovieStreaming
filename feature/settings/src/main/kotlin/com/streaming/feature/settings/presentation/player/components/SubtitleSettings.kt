package com.streaming.feature.settings.presentation.player.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun SubtitleSettings(value: String = "") {
    Text(text = "SubtitleSettings" + if (value.isNotBlank()) ": $value" else "")
}
