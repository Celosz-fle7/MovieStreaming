package com.streaming.core.network.newtv

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AppSettingsData(
    val defaultQuality: String = "Auto",
    val preferredAudioLang: String = "Indonesia",
    val preferredSubtitleLang: String = "Indonesia",
    val subtitleSize: String = "Sedang",
    val aspectMode: String = "Fit",
    val skipIntro: Boolean = true,
    val themeMode: String = "Dark",
    val parentalEnabled: Boolean = false,
    val parentalPin: String = "",
    val parentalMaxRating: String = "18+",
    val profileName: String = "Pengguna"
)

object AppSettingsStore {
    private const val PREFS_NAME = "streaming_app_settings"
    private var prefs: SharedPreferences? = null

    private val _settings = MutableStateFlow(AppSettingsData())
    val settings: StateFlow<AppSettingsData> = _settings.asStateFlow()

    fun init(context: Context) {
        if (prefs != null) return
        val p = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs = p
        _settings.value = AppSettingsData(
            defaultQuality = p.getString("defaultQuality", "Auto") ?: "Auto",
            preferredAudioLang = p.getString("preferredAudioLang", "Indonesia") ?: "Indonesia",
            preferredSubtitleLang = p.getString("preferredSubtitleLang", "Indonesia") ?: "Indonesia",
            subtitleSize = p.getString("subtitleSize", "Sedang") ?: "Sedang",
            aspectMode = p.getString("aspectMode", "Fit") ?: "Fit",
            skipIntro = p.getBoolean("skipIntro", true),
            themeMode = p.getString("themeMode", "Dark") ?: "Dark",
            parentalEnabled = p.getBoolean("parentalEnabled", false),
            parentalPin = p.getString("parentalPin", "") ?: "",
            parentalMaxRating = p.getString("parentalMaxRating", "18+") ?: "18+",
            profileName = p.getString("profileName", "Pengguna") ?: "Pengguna"
        )
    }

    fun updateQuality(value: String) {
        _settings.value = _settings.value.copy(defaultQuality = value)
        prefs?.edit()?.putString("defaultQuality", value)?.apply()
    }

    fun updateAudioLang(value: String) {
        _settings.value = _settings.value.copy(preferredAudioLang = value)
        prefs?.edit()?.putString("preferredAudioLang", value)?.apply()
    }

    fun updateSubtitleLang(value: String) {
        _settings.value = _settings.value.copy(preferredSubtitleLang = value)
        prefs?.edit()?.putString("preferredSubtitleLang", value)?.apply()
    }

    fun updateSubtitleSize(value: String) {
        _settings.value = _settings.value.copy(subtitleSize = value)
        prefs?.edit()?.putString("subtitleSize", value)?.apply()
    }

    fun updateAspectMode(value: String) {
        _settings.value = _settings.value.copy(aspectMode = value)
        prefs?.edit()?.putString("aspectMode", value)?.apply()
    }

    fun updateSkipIntro(value: Boolean) {
        _settings.value = _settings.value.copy(skipIntro = value)
        prefs?.edit()?.putBoolean("skipIntro", value)?.apply()
    }

    fun updateThemeMode(value: String) {
        _settings.value = _settings.value.copy(themeMode = value)
        prefs?.edit()?.putString("themeMode", value)?.apply()
    }

    fun updateParentalEnabled(enabled: Boolean) {
        _settings.value = _settings.value.copy(parentalEnabled = enabled)
        prefs?.edit()?.putBoolean("parentalEnabled", enabled)?.apply()
    }

    fun updateParentalPin(pin: String) {
        _settings.value = _settings.value.copy(parentalPin = pin)
        prefs?.edit()?.putString("parentalPin", pin)?.apply()
    }

    fun updateParentalMaxRating(rating: String) {
        _settings.value = _settings.value.copy(parentalMaxRating = rating)
        prefs?.edit()?.putString("parentalMaxRating", rating)?.apply()
    }

    fun updateProfileName(name: String) {
        val clean = name.trim().ifBlank { "Pengguna" }
        _settings.value = _settings.value.copy(profileName = clean)
        prefs?.edit()?.putString("profileName", clean)?.apply()
    }
}
