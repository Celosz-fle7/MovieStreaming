package com.streaming.feature.subscription.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PlansScreen(onSelectPlan: (String) -> Unit = {}) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Subscription Plans", style = MaterialTheme.typography.headlineMedium)
        listOf("Free", "Premium Monthly", "Premium Yearly").forEach { plan ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(plan)
                    TextButton(onClick = { onSelectPlan(plan) }) { Text("Choose") }
                }
            }
        }
    }
}
