package com.streaming.feature.settings.presentation.account.overview

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AccountOverviewScreen(onBack: () -> Unit = {}) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Account Overview", style = MaterialTheme.typography.headlineMedium)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Account Info", style = MaterialTheme.typography.titleMedium)
                Text("user@example.com", style = MaterialTheme.typography.bodyMedium)
                Text("Status: Active · Plan: Free", style = MaterialTheme.typography.bodySmall)
            }
        }
        OutlinedButton(onClick = onBack) { Text("Back") }
    }
}
