package com.streaming.feature.drawer.presentation.tv

import androidx.compose.runtime.Composable
import com.streaming.feature.drawer.presentation.DrawerScreen

@Composable
fun TvNavigationDrawer(onNavigate: (String) -> Unit = {}) {
    DrawerScreen(onNavigate = onNavigate)
}
