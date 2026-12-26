package com.streaming.platform.phone.navigation

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.ErrorRed
import com.streaming.core.designsystem.theme.FocusGlowIndigo
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.designsystem.theme.SurfaceDark
import com.streaming.core.network.newtv.NewTvSession
import com.streaming.feature.updatecenter.presentation.UpdateCheckPopup
import com.streaming.platform.phone.components.ProviderSheet
import com.streaming.platform.shared.OtpGate
import kotlinx.coroutines.launch

@Composable
fun PhoneAppRoot() {
    OtpGate { PhoneAppContent() }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PhoneAppContent() {
    val context = LocalContext.current
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: PhoneRoute.HOME
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showProviders by remember { mutableStateOf(false) }
    var activeProviderId by remember { mutableStateOf(NewTvSession.ott) }
    var showExitDialog by remember { mutableStateOf(false) }
    var activeHomeTab by remember { mutableStateOf(NewTvSession.activeHomeTab) }

    // Fixed: includes PhoneRoute.PROFILE (tab 5) so bottom bar never disappears on Profile tab
    val showBottomBar = currentRoute in setOf(
        PhoneRoute.HOME,
        PhoneRoute.DISCOVER,
        PhoneRoute.MY_LIST,
        PhoneRoute.DOWNLOADS,
        PhoneRoute.PROFILE
    )

    // Exit confirmation dialog when pressing Back on the Home root (or when Drawer is open, close Drawer first)
    BackHandler(enabled = drawerState.isOpen) {
        scope.launch { drawerState.close() }
    }
    BackHandler(enabled = !drawerState.isOpen && currentRoute == PhoneRoute.HOME) {
        showExitDialog = true
    }

    PhoneDrawerHost(
        drawerState = drawerState,
        onNavigate = { route ->
            navController.navigate(route) {
                launchSingleTop = true
            }
        }
    ) {
        Scaffold(
            containerColor = BackgroundDark,
            bottomBar = {
                if (showBottomBar) {
                    PhoneBottomBar(
                        currentRoute = currentRoute,
                        selectedHomeTab = activeHomeTab,
                        onSelectHomeTab = { tabId ->
                            activeHomeTab = tabId
                            NewTvSession.activeHomeTab = tabId
                            if (currentRoute != PhoneRoute.HOME) {
                                navController.navigate(PhoneRoute.HOME) {
                                    popUpTo(PhoneRoute.HOME) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        onNavigate = { route ->
                            navController.navigate(route) {
                                popUpTo(PhoneRoute.HOME) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        ) { padding ->
            PhoneNavGraph(
                navController = navController,
                modifier = Modifier.padding(padding),
                selectedHomeTab = activeHomeTab,
                selectedProviderId = activeProviderId,
                onOpenDrawer = { scope.launch { drawerState.open() } },
                onOpenProviders = {
                    activeProviderId = NewTvSession.ott
                    showProviders = true
                }
            )
        }
    }

    if (showProviders) {
        ProviderSheet(
            selectedProviderId = activeProviderId,
            onDismiss = { showProviders = false },
            onSelectProvider = { providerId ->
                activeProviderId = providerId
                NewTvSession.ott = providerId
            }
        )
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            containerColor = SurfaceDark,
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.border(1.dp, OutlineDark, RoundedCornerShape(22.dp)),
            icon = {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(PrimaryDark.copy(alpha = 0.25f), FocusGlowIndigo.copy(alpha = 0.25f))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.ExitToApp,
                        contentDescription = null,
                        tint = ErrorRed,
                        modifier = Modifier.size(24.dp)
                    )
                }
            },
            title = {
                Text(
                    text = "Keluar dari Aplikasi?",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            },
            text = {
                Text(
                    text = "Progres tontonan terakhir kamu tetap tersimpan. Yakin ingin menutup StreamingVOD sekarang?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showExitDialog = false
                        (context as? Activity)?.finish()
                    },
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)
                ) {
                    Text("Keluar", color = Color.White, fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showExitDialog = false },
                    shape = RoundedCornerShape(50)
                ) {
                    Text("Batal", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        )
    }

    UpdateCheckPopup()
}
