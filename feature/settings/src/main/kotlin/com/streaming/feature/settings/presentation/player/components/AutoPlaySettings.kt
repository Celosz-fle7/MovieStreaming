package com.streaming.feature.settings.presentation.player.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun AutoPlaySettings(value: String = "") {
    Text(text = "AutoPlaySettings" + if (value.isNotBlank()) ": $value" else "")
}
