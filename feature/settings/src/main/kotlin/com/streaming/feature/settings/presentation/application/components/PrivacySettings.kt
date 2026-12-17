package com.streaming.feature.settings.presentation.application.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun PrivacySettings(value: String = "") {
    Text(text = "PrivacySettings" + if (value.isNotBlank()) ": $value" else "")
}
