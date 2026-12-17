package com.streaming.platform.tv.navigation

class TvFocusManager {
    private val history = mutableListOf<String>()
    fun rememberFocus(key: String) { history.add(key) }
    fun restoreFocus(): String? = history.lastOrNull()
}
