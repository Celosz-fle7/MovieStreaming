package com.streaming.feature.settings.presentation.player.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun DataSaverSettings(value: String = "") {
    Text(text = "DataSaverSettings" + if (value.isNotBlank()) ": $value" else "")
}
