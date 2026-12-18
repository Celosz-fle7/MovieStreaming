package com.streaming.platform.tv.navigation

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.focusGroup
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.designsystem.theme.SurfaceDark
import com.streaming.feature.updatecenter.presentation.UpdateCheckPopup
import com.streaming.platform.shared.OtpGate

@Composable
fun TvAppRoot() {
    OtpGate { TvAppContent() }
}

@Composable
private fun TvAppContent() {
    val context = LocalContext.current
    val activity = context as? Activity
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: TvRoute.HOME
    val sidebarState = rememberTvSidebarState()
    var showExitDialog by remember { mutableStateOf(false) }

    val isPlayerRoute = currentRoute.startsWith("player/")

    // Global TV remote Back logic: exit dialog on Home, normal pop elsewhere
    BackHandler(enabled = !isPlayerRoute) {
        if (currentRoute == TvRoute.HOME) {
            showExitDialog = true
        } else {
            val popped = navController.popBackStack()
            if (!popped) {
                showExitDialog = true
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            // Zone 1: Left Sidebar Navigation Zone (hidden on full-screen player)
            if (!isPlayerRoute) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .focusGroup()
                ) {
                    TvMainSidebar(
                        selectedRoute = currentRoute,
                        sidebarState = sidebarState,
                        onNavigate = { route ->
                            navController.navigate(route) {
                                launchSingleTop = true
                            }
                        }
                    )
                }
            }
            // Zone 2: Main Content Zone
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .focusGroup()
            ) {
                TvNavGraph(navController = navController)
            }
        }

        UpdateCheckPopup()

        if (showExitDialog) {
            Dialog(onDismissRequest = { showExitDialog = false }) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = SurfaceDark,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, OutlineDark, RoundedCornerShape(20.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(Spacing.xl),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        Text(
                            text = "Keluar dari Aplikasi?",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Tekan Keluar untuk menutup StreamingVOD TV.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(Spacing.sm))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                        ) {
                            OutlinedButton(
                                onClick = { showExitDialog = false },
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Batal", color = Color.White)
                            }
                            Button(
                                onClick = {
                                    showExitDialog = false
                                    activity?.finish()
                                },
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryDark),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Keluar", color = Color.White, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }
        }
    }
}
