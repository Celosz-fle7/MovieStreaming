package com.streaming.app

import androidx.compose.runtime.Composable

@Composable
fun AppEntry(isTv: Boolean = false) {
    if (isTv) {
        com.streaming.platform.tv.navigation.TvAppRoot()
    } else {
        com.streaming.platform.phone.navigation.PhoneAppRoot()
    }
}
