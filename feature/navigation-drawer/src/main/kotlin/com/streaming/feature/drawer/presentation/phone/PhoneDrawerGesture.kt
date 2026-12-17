package com.streaming.feature.drawer.presentation.phone

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.streaming.feature.drawer.presentation.DrawerScreen

@Composable
fun PhoneDrawerGesture(onNavigate: (String) -> Unit = {}) {
    DrawerScreen(onNavigate = onNavigate)
}
