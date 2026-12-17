package com.streaming.feature.settings.presentation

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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing

private fun categoryIcon(id: String): ImageVector = when (id) {
    "appearance" -> Icons.Filled.Palette
    "player" -> Icons.Filled.PlayArrow
    "application" -> Icons.Filled.Info
    "data" -> Icons.Filled.Storage
    "provider" -> Icons.Filled.Cloud
    "catalog" -> Icons.Filled.Movie
    "genre" -> Icons.Filled.Category
    "filter" -> Icons.Filled.Tune
    "update" -> Icons.Filled.Refresh
    else -> Icons.Filled.Settings
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsHomeScreen(
    onNavigate: (String) -> Unit = {},
    onOpenCategory: (String) -> Unit = onNavigate,
    onOpenAccount: () -> Unit = { onNavigate("settings/account") },
    onBack: () -> Unit = {}
) {
    val state = SettingsHomeState()
    Scaffold(
        topBar = { TopAppBar(title = { Text("Settings") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            item {
                Card(
                    onClick = onOpenAccount,
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(Color(0xFF1A237E), Color(0xFF283593), Color(0xFF15151C))
                                )
                            )
                            .padding(Spacing.lg),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .background(Color.White.copy(alpha = 0.16f), RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.Person, contentDescription = null, tint = Color.White)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = state.accountEntryTitle, style = MaterialTheme.typography.titleLarge, color = Color.White)
                            Text(text = "Overview, profiles, subscription, security, devices", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.78f))
                        }
                        Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = Color.White)
                    }
                }
            }
            items(state.categories, key = { it.id }) { category ->
                Card(
                    onClick = { onOpenCategory(category.route) },
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(Spacing.sm),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            when (category.id) {
                                                "appearance" -> Color(0xFF6A1B9A)
                                                "player" -> Color(0xFFB71C1C)
                                                "application" -> Color(0xFF00695C)
                                                "data" -> Color(0xFF37474F)
                                                "provider" -> Color(0xFF0D47A1)
                                                "catalog" -> Color(0xFFE65100)
                                                "genre" -> Color(0xFFAD1457)
                                                "update" -> Color(0xFF00897B)
                                                else -> Color(0xFF283593)
                                            },
                                            Color(0xFF15151C)
                                        )
                                    ),
                                    RoundedCornerShape(14.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(categoryIcon(category.id), contentDescription = null, tint = Color.White)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = category.title, style = MaterialTheme.typography.titleMedium)
                            Text(text = category.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
