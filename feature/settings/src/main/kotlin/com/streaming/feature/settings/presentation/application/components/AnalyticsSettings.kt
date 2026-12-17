package com.streaming.feature.settings.presentation.application.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun AnalyticsSettings(value: String = "") {
    Text(text = "AnalyticsSettings" + if (value.isNotBlank()) ": $value" else "")
}
