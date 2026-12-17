package com.streaming.feature.parentalcontrol.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AgeRestrictionScreen(onBack: () -> Unit = {}) {
    var limit by remember { mutableStateOf("All ages") }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Age Restriction", style = MaterialTheme.typography.headlineMedium)
        listOf("All ages", "7+", "13+", "17+", "18+").forEach { option ->
            FilterChip(selected = limit == option, onClick = { limit = option }, label = { Text(option) })
        }
    }
}
