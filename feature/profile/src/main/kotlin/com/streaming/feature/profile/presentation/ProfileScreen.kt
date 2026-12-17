package com.streaming.feature.profile.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.AppButton
import com.streaming.core.designsystem.theme.Spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(onBack: () -> Unit = {}) {
    val viewModel = remember { ProfileViewModel() }
    val state by viewModel.state.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(Spacing.lg)) {
        Text(text = "Profiles", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(Spacing.lg))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(Spacing.sm), modifier = Modifier.weight(1f)) {
            items(state.profiles, key = { it.id }) { profile ->
                Card(
                    onClick = { viewModel.dispatch(ProfileIntent.SelectProfile(profile.id)) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(modifier = Modifier.padding(Spacing.lg), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text(text = profile.name, style = MaterialTheme.typography.titleMedium)
                            Text(text = if (profile.isKids) "Kids Profile" else "Standard Profile", style = MaterialTheme.typography.bodySmall)
                        }
                        if (profile.id == state.activeProfileId) Text(text = "Active", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
        AppButton(text = "Add Profile", onClick = { viewModel.dispatch(ProfileIntent.CreateProfile("New Profile")) }, modifier = Modifier.fillMaxWidth())
        TextButton(onClick = onBack) { Text("Back") }
    }
}
