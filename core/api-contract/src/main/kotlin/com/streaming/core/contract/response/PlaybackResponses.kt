package com.streaming.core.contract.response

data class PlaybackSessionResponse(
    val sessionId: String = "",
    val contentId: String = "",
    val manifestUrl: String = "",
    val licenseUrl: String? = null,
    val drmScheme: String? = null,
    val subtitleTracks: List<PlaybackTrackResponse> = emptyList(),
    val audioTracks: List<PlaybackTrackResponse> = emptyList(),
    val qualities: List<PlaybackQualityResponse> = emptyList(),
    val resumePositionMs: Long = 0L
)

data class PlaybackTrackResponse(
    val id: String = "",
    val language: String = "",
    val label: String = "",
    val url: String? = null,
    val default: Boolean = false
)

data class PlaybackQualityResponse(
    val id: String = "",
    val label: String = "",
    val height: Int = 0,
    val bitrate: Long = 0L
)
