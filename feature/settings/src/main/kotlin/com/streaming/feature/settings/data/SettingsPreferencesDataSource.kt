package com.streaming.feature.settings.data

import com.streaming.core.datastore.SettingsPreferences
import android.content.Context

class SettingsPreferencesDataSource(context: Context) {
    private val prefs = SettingsPreferences(context)
    val colorTheme = prefs.colorTheme
}
