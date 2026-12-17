package com.streaming.feature.settings.presentation.application.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun CacheSettings(value: String = "") {
    Text(text = "CacheSettings" + if (value.isNotBlank()) ": $value" else "")
}
