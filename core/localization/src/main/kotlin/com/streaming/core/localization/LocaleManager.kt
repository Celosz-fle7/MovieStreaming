package com.streaming.core.localization

data class AppLanguage(val code: String, val label: String)

object LocaleManager {
    val supportedLanguages = listOf(
        AppLanguage("id", "Bahasa Indonesia"),
        AppLanguage("en", "English")
    )
}
