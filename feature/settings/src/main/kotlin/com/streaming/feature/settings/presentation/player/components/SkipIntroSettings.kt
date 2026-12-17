package com.streaming.feature.settings.presentation.player.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun SkipIntroSettings(value: String = "") {
    Text(text = "SkipIntroSettings" + if (value.isNotBlank()) ": $value" else "")
}
