package com.streaming.feature.drawer.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing

private fun iconFor(id: String): ImageVector = when (id) {
    "home" -> Icons.Filled.Home
    "discover" -> Icons.Filled.Explore
    "mylist" -> Icons.Filled.Star
    "downloads" -> Icons.Filled.Download
    "live" -> Icons.Filled.Tv
    "update" -> Icons.Filled.Refresh
    "settings" -> Icons.Filled.Settings
    "profile" -> Icons.Filled.Person
    "help" -> Icons.Filled.Info
    else -> Icons.Filled.List
}

@Composable
fun DrawerScreen(
    onNavigate: (String) -> Unit = {},
    onClose: () -> Unit = {}
) {
    val state = remember { DrawerState() }
    ModalDrawerSheet(
        modifier = Modifier.width(304.dp),
        drawerContainerColor = MaterialTheme.colorScheme.surface
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFFB71C1C), Color(0xFF3B0D16), Color(0xFF15151C))
                    )
                )
                .padding(horizontal = Spacing.lg, vertical = Spacing.xl)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.md)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Spacing.md)) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "MP",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = state.activeProfileName, style = MaterialTheme.typography.titleMedium, color = Color.White)
                        Text(text = "Switch profile", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.72f))
                    }
                    IconButton(onClick = onClose) {
                        Icon(Icons.Filled.Close, contentDescription = "Close", tint = Color.White)
                    }
                }
                Text(text = "StreamingVOD", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.85f))
            }
        }
        Spacer(modifier = Modifier.height(Spacing.sm))
        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(horizontal = Spacing.sm)) {
            items(state.items, key = { it.id }) { item ->
                NavigationDrawerItem(
                    icon = { Icon(iconFor(item.id), contentDescription = item.label) },
                    label = { Text(item.label) },
                    selected = item.id == "home",
                    onClick = {
                        onNavigate(item.route)
                        onClose()
                    },
                    badge = item.badge?.let { { Badge { Text(it) } } },
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }
        }
        HorizontalDivider()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.lg, vertical = Spacing.md),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Version ${state.versionName}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (state.hasUpdate) {
                Badge { Text("Update") }
            }
        }
    }
}
