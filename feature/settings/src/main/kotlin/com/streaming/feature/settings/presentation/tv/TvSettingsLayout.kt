package com.streaming.feature.settings.presentation.tv

import androidx.compose.runtime.Composable
import com.streaming.feature.settings.presentation.SettingsHomeScreen

@Composable
fun TvSettingsLayout(onNavigate: (String) -> Unit = {}) {
    SettingsHomeScreen(onNavigate = onNavigate)
}
