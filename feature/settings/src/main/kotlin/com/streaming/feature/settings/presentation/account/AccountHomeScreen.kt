package com.streaming.feature.settings.presentation.account

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountHomeScreen(onOpenSection: (String) -> Unit = {}, onBack: () -> Unit = {}) {
    val state = AccountState()
    Scaffold(topBar = { TopAppBar(title = { Text("Account & Profile") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            items(state.sections, key = { it.id }) { section ->
                Card(onClick = { onOpenSection(section.id) }, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(Spacing.lg)) {
                        Text(text = section.title, style = MaterialTheme.typography.titleMedium)
                        Text(text = section.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            item { TextButton(onClick = onBack) { Text("Back") } }
        }
    }
}
