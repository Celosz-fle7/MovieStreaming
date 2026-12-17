package com.streaming.platform.phone.components

import androidx.compose.runtime.Composable
import com.streaming.platform.phone.navigation.PhoneBottomBar

@Composable
fun PhoneBottomNavigation(currentRoute: String, onNavigate: (String) -> Unit) {
    PhoneBottomBar(currentRoute, onNavigate)
}