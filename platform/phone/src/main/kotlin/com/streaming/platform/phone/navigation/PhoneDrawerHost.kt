package com.streaming.platform.phone.navigation

import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import com.streaming.feature.drawer.presentation.DrawerScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhoneDrawerHost(
    onNavigate: (String) -> Unit,
    content: @Composable () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerScreen(onNavigate = {
                onNavigate(it)
            })
        }
    ) {
        content()
    }
}
