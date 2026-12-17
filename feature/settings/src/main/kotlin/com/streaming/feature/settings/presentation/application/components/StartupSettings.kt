package com.streaming.feature.settings.presentation.application.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun StartupSettings(value: String = "") {
    Text(text = "StartupSettings" + if (value.isNotBlank()) ": $value" else "")
}
