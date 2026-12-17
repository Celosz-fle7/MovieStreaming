package com.streaming.feature.drawer.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun DrawerScreen(onNavigate: (String) -> Unit = {}) {
    val state = remember { DrawerState() }
    ModalDrawerSheet(modifier = Modifier.width(300.dp)) {
        Column(modifier = Modifier.padding(Spacing.lg)) {
            Text(text = "StreamingVOD", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(Spacing.xs))
            Text(text = state.activeProfileName, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        HorizontalDivider()
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(state.items, key = { it.id }) { item ->
                NavigationDrawerItem(
                    label = { Text(item.label) },
                    selected = item.id == "home",
                    onClick = { onNavigate(item.route) },
                    badge = item.badge?.let { { Text(it) } },
                    modifier = Modifier.padding(horizontal = Spacing.sm, vertical = 2.dp)
                )
            }
        }
        HorizontalDivider()
        Text(
            text = "Version ${state.versionName}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(Spacing.lg)
        )
    }
}
