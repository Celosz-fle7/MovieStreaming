package com.streaming.app

import androidx.compose.runtime.Composable
import com.streaming.platform.phone.PhoneAppRoot

@Composable
fun AppEntry(isTv: Boolean = false) {
    if (isTv) {
        com.streaming.platform.tv.TvAppRoot()
    } else {
        PhoneAppRoot()
    }
}
