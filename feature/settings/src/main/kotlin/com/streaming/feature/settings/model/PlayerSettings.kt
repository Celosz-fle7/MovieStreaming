package com.streaming.feature.settings.model

data class PlayerSettings(
    val quality: String = "auto",
    val audioLanguage: String = "default",
    val subtitleLanguage: String = "off",
    val playbackSpeed: Float = 1.0f,
    val autoPlay: Boolean = true,
    val skipIntro: Boolean = false,
    val nextEpisode: Boolean = true,
    val dataSaver: Boolean = false,
    val pictureInPicture: Boolean = true
)