package com.streaming.feature.settings.model

data class AppearanceSettings(
    val themeMode: String = "dark",
    val colorTheme: String = "red",
    val language: String = "id",
    val fontSize: String = "medium",
    val posterLayout: String = "portrait",
    val gridDensity: String = "comfortable",
    val animations: Boolean = true,
    val tvFocusHighlight: Boolean = true
)