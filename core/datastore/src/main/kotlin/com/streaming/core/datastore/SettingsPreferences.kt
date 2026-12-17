package com.streaming.core.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore by preferencesDataStore(name = "settings_preferences")

class SettingsPreferences(private val context: Context) {
    private val colorThemeKey = stringPreferencesKey("color_theme")
    private val posterLayoutKey = stringPreferencesKey("poster_layout")
    private val gridDensityKey = stringPreferencesKey("grid_density")
    private val fontSizeKey = stringPreferencesKey("font_size")

    val colorTheme: Flow<String> = context.settingsDataStore.data.map { it[colorThemeKey] ?: "red" }
    val posterLayout: Flow<String> = context.settingsDataStore.data.map { it[posterLayoutKey] ?: "portrait" }
    val gridDensity: Flow<String> = context.settingsDataStore.data.map { it[gridDensityKey] ?: "comfortable" }
    val fontSize: Flow<String> = context.settingsDataStore.data.map { it[fontSizeKey] ?: "medium" }

    suspend fun setColorTheme(value: String) { context.settingsDataStore.edit { it[colorThemeKey] = value } }
    suspend fun setPosterLayout(value: String) { context.settingsDataStore.edit { it[posterLayoutKey] = value } }
    suspend fun setGridDensity(value: String) { context.settingsDataStore.edit { it[gridDensityKey] = value } }
    suspend fun setFontSize(value: String) { context.settingsDataStore.edit { it[fontSizeKey] = value } }
}
