package com.streaming.platform.phone.components

import androidx.compose.runtime.Composable
import com.streaming.feature.drawer.presentation.DrawerScreen

@Composable
fun PhoneDrawer(onNavigate: (String) -> Unit = {}) { DrawerScreen(onNavigate = onNavigate) }