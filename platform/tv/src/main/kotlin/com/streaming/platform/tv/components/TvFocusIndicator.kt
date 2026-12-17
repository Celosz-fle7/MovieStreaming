package com.streaming.platform.tv.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme

@Composable
fun TvFocusIndicator(content: @Composable () -> Unit) {
    Box(modifier = Modifier.border(2.dp, MaterialTheme.colorScheme.primary)) { content() }
}