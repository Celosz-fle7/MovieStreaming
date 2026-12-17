package com.streaming.feature.settings.presentation.application.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BackgroundSettings(value: String = "") {
    Text(text = "BackgroundSettings" + if (value.isNotBlank()) ": $value" else "")
}
