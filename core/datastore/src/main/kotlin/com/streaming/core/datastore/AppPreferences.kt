package com.streaming.core.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "streaming_vod_preferences")

class AppPreferences(private val context: Context) {

    private val themeKey = stringPreferencesKey("theme_mode")
    private val activeProfileKey = stringPreferencesKey("active_profile_id")
    private val onboardingDoneKey = booleanPreferencesKey("onboarding_done")
    private val languageKey = stringPreferencesKey("language")

    val themeMode: Flow<String> = context.dataStore.data.map { it[themeKey] ?: "dark" }
    val activeProfileId: Flow<String> = context.dataStore.data.map { it[activeProfileKey] ?: "profile-1" }
    val onboardingDone: Flow<Boolean> = context.dataStore.data.map { it[onboardingDoneKey] ?: false }
    val language: Flow<String> = context.dataStore.data.map { it[languageKey] ?: "id" }

    suspend fun setThemeMode(value: String) {
        context.dataStore.edit { it[themeKey] = value }
    }

    suspend fun setActiveProfileId(value: String) {
        context.dataStore.edit { it[activeProfileKey] = value }
    }

    suspend fun setOnboardingDone(value: Boolean) {
        context.dataStore.edit { it[onboardingDoneKey] = value }
    }

    suspend fun setLanguage(value: String) {
        context.dataStore.edit { it[languageKey] = value }
    }
}
