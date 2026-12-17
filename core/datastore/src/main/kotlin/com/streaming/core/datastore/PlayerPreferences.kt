package com.streaming.core.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.playerDataStore by preferencesDataStore(name = "player_preferences")

class PlayerPreferences(private val context: Context) {
    private val qualityKey = stringPreferencesKey("quality")
    private val autoPlayKey = booleanPreferencesKey("auto_play")
    private val skipIntroKey = booleanPreferencesKey("skip_intro")
    private val nextEpisodeKey = booleanPreferencesKey("next_episode")
    private val pipKey = booleanPreferencesKey("picture_in_picture")
    private val speedKey = floatPreferencesKey("playback_speed")

    val quality: Flow<String> = context.playerDataStore.data.map { it[qualityKey] ?: "auto" }
    val autoPlay: Flow<Boolean> = context.playerDataStore.data.map { it[autoPlayKey] ?: true }
    val skipIntro: Flow<Boolean> = context.playerDataStore.data.map { it[skipIntroKey] ?: false }
    val nextEpisode: Flow<Boolean> = context.playerDataStore.data.map { it[nextEpisodeKey] ?: true }
    val pictureInPicture: Flow<Boolean> = context.playerDataStore.data.map { it[pipKey] ?: true }
    val playbackSpeed: Flow<Float> = context.playerDataStore.data.map { it[speedKey] ?: 1.0f }

    suspend fun setQuality(value: String) { context.playerDataStore.edit { it[qualityKey] = value } }
    suspend fun setAutoPlay(value: Boolean) { context.playerDataStore.edit { it[autoPlayKey] = value } }
    suspend fun setSkipIntro(value: Boolean) { context.playerDataStore.edit { it[skipIntroKey] = value } }
    suspend fun setNextEpisode(value: Boolean) { context.playerDataStore.edit { it[nextEpisodeKey] = value } }
    suspend fun setPictureInPicture(value: Boolean) { context.playerDataStore.edit { it[pipKey] = value } }
    suspend fun setPlaybackSpeed(value: Float) { context.playerDataStore.edit { it[speedKey] = value } }
}
