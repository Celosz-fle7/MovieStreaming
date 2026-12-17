package com.streaming.feature.settings.presentation.application.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun PermissionSettings(value: String = "") {
    Text(text = "PermissionSettings" + if (value.isNotBlank()) ": $value" else "")
}
