package com.streaming.feature.settings.presentation.player.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun AudioSettings(value: String = "") {
    Text(text = "AudioSettings" + if (value.isNotBlank()) ": $value" else "")
}
