package com.streaming.platform.tv.layout

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun TvMainLayout(sidebar: @Composable () -> Unit, content: @Composable () -> Unit) {
    Row(modifier = Modifier.fillMaxSize()) { sidebar(); content() }
}