package com.streaming.platform.tv.sidebar

import androidx.compose.runtime.Composable
import com.streaming.platform.tv.navigation.TvMainSidebar

@Composable
fun TvSidebarNavigation(selectedRoute: String, onNavigate: (String) -> Unit) {
    TvMainSidebar(selectedRoute = selectedRoute, onNavigate = onNavigate)
}