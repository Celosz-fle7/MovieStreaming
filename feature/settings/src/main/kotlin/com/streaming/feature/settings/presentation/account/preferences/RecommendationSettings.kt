package com.streaming.feature.settings.presentation.account.preferences

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme

@Composable
fun RecommendationSettings(onBack: () -> Unit = {}) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) { Text("Recommendation Settings", style = MaterialTheme.typography.headlineMedium) }
}
