package com.streaming.feature.auth.presentation.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun AuthErrorView(message: String = "") {
    Text(text = message)
}
