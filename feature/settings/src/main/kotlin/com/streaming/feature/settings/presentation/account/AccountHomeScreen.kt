package com.streaming.feature.settings.presentation.account

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing

private fun accountIcon(id: String): ImageVector = when (id) {
    "overview" -> Icons.Filled.Person
    "profiles" -> Icons.Filled.SwitchAccount
    "subscription" -> Icons.Filled.Receipt
    "security" -> Icons.Filled.Lock
    "devices" -> Icons.Filled.Tv
    "parental" -> Icons.Filled.Shield
    "privacy" -> Icons.Filled.Info
    "preferences" -> Icons.Filled.Favorite
    else -> Icons.Filled.Info
}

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
                Card(onClick = { onOpenSection(section.id) }, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(Spacing.md),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.16f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(accountIcon(section.id), contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = section.title, style = MaterialTheme.typography.titleMedium)
                            Text(text = section.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            item { TextButton(onClick = onBack) { Text("Back") } }
        }
    }
}
