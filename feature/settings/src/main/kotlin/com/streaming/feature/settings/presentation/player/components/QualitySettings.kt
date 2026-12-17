package com.streaming.feature.settings.presentation.player.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun QualitySettings(value: String = "") {
    Text(text = "QualitySettings" + if (value.isNotBlank()) ": $value" else "")
}
