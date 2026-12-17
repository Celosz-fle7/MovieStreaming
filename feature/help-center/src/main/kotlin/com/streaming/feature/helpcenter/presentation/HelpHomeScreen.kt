package com.streaming.feature.helpcenter.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HelpHomeScreen(onBack: () -> Unit = {}) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Help Center", style = MaterialTheme.typography.headlineMedium)
        Card(modifier = Modifier.fillMaxWidth()) { Text("FAQ", modifier = Modifier.padding(16.dp)) }
        Card(modifier = Modifier.fillMaxWidth()) { Text("Contact Support", modifier = Modifier.padding(16.dp)) }
        Card(modifier = Modifier.fillMaxWidth()) { Text("Report a Problem", modifier = Modifier.padding(16.dp)) }
    }
}
