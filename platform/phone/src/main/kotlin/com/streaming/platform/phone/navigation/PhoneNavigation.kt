package com.streaming.platform.phone.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.streaming.feature.drawer.presentation.DrawerScreen

@Composable
fun PhoneAppRoot() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: PhoneRoute.HOME
    val showBottomBar = currentRoute in setOf(
        PhoneRoute.HOME, PhoneRoute.SEARCH, PhoneRoute.MY_LIST, PhoneRoute.SETTINGS
    )

    Scaffold(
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
        PhoneDrawerHost(onNavigate = { route ->
            navController.navigate(route)
        }) {
            PhoneNavGraph(
                navController = navController,
                onOpenDrawer = { navController.navigate(PhoneRoute.PROFILE) }
            )
        }
    }
}
