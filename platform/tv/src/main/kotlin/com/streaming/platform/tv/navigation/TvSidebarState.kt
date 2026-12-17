package com.streaming.platform.tv.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class TvSidebarState {
    var expanded by mutableStateOf(true)
    var selectedRoute by mutableStateOf(TvRoute.HOME)
}

@Composable
fun rememberTvSidebarState(): TvSidebarState = remember { TvSidebarState() }
