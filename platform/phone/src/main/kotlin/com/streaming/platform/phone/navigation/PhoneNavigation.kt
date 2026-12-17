package com.streaming.platform.phone.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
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
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: PhoneRoute.HOME
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showProviders by remember { mutableStateOf(false) }
    var selectedProvider by remember { mutableStateOf("All Providers") }
    val showBottomBar = currentRoute in setOf(
        PhoneRoute.HOME,
        PhoneRoute.DISCOVER,
        PhoneRoute.MY_LIST,
        PhoneRoute.DOWNLOADS,
        PhoneRoute.SETTINGS
    )

    PhoneDrawerHost(
        drawerState = drawerState,
        onNavigate = { route ->
            navController.navigate(route) {
                launchSingleTop = true
            }
        }
    ) {
        Scaffold(
            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.background,
            bottomBar = {
                if (showBottomBar) {
                    PhoneBottomBar(currentRoute = currentRoute, onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(PhoneRoute.HOME) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    })
                }
            }
        ) { padding ->
            PhoneNavGraph(
                navController = navController,
                modifier = Modifier.padding(padding),
                onOpenDrawer = { scope.launch { drawerState.open() } },
                onOpenProviders = { showProviders = true }
            )
        }
    }

    if (showProviders) {
        ProviderSheet(
            selectedProvider = selectedProvider,
            onDismiss = { showProviders = false },
            onSelectProvider = { selectedProvider = it }
        )
    }

    UpdateCheckPopup()
}
