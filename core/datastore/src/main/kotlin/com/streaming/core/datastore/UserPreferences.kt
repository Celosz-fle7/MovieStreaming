package com.streaming.core.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.userDataStore by preferencesDataStore(name = "user_preferences")

class UserPreferences(private val context: Context) {
    private val displayNameKey = stringPreferencesKey("display_name")
    private val emailKey = stringPreferencesKey("email")

    val displayName: Flow<String> = context.userDataStore.data.map { it[displayNameKey] ?: "" }
    val email: Flow<String> = context.userDataStore.data.map { it[emailKey] ?: "" }

    suspend fun saveProfile(name: String, email: String) {
        context.userDataStore.edit {
            it[displayNameKey] = name
            it[emailKey] = email
        }
    }
}
