package com.streaming.platform.phone.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun rememberPhoneNavigationState(): PhoneNavigationState {
    val state = remember { PhoneNavigationState() }
    return state
}

class PhoneNavigationState {
    var drawerOpen by mutableStateOf(false)
    var currentRoute by mutableStateOf(PhoneRoute.HOME)
}
