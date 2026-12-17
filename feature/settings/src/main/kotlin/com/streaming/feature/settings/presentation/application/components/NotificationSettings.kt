package com.streaming.feature.settings.presentation.application.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun NotificationSettings(value: String = "") {
    Text(text = "NotificationSettings" + if (value.isNotBlank()) ": $value" else "")
}
