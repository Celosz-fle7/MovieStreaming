package com.streaming.platform.tv.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun TvFocusableButton(text: String, onClick: () -> Unit = {}) { Button(onClick = onClick) { Text(text) } }