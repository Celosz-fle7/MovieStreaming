package com.streaming.platform.tv.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.streaming.feature.updatecenter.presentation.UpdateCheckPopup
import com.streaming.platform.shared.OtpGate

@Composable
fun TvAppRoot() {
    OtpGate { TvAppContent() }
}

@Composable
private fun TvAppContent() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: TvRoute.HOME
    val sidebarState = rememberTvSidebarState()
    Box(modifier = Modifier.fillMaxSize()) {
        Row(modifier = Modifier.fillMaxSize()) {
            TvMainSidebar(
                selectedRoute = currentRoute,
                sidebarState = sidebarState,
                onNavigate = { route ->
                    navController.navigate(route) {
                        launchSingleTop = true
                    }
                }
            )
            TvNavGraph(navController = navController)
        }
        UpdateCheckPopup()
    }
}
