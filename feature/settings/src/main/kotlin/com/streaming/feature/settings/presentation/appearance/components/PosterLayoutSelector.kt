package com.streaming.feature.settings.presentation.appearance.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PosterLayoutSelector(title: String = "PosterLayoutSelector") {
    var enabled by remember { mutableStateOf(true) }
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = title)
        Switch(checked = enabled, onCheckedChange = { enabled = it })
    }
}
