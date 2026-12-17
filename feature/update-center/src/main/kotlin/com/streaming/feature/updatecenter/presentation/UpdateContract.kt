package com.streaming.feature.updatecenter.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class VersionInfo(
    val versionCode: Int = 1,
    val versionName: String = "1.0.0",
    val mandatory: Boolean = false,
    val apkUrl: String = "",
    val releaseNotes: List<String> = emptyList(),
    val maintenance: Boolean = false,
    val maintenanceMessage: String = ""
)

data class UpdateState(
    val loading: Boolean = false,
    val currentVersionName: String = "1.0.0",
    val currentVersionCode: Int = 1,
    val latest: VersionInfo? = null,
    val updateAvailable: Boolean = false,
    val downloading: Boolean = false,
    val progress: Int = 0,
    val history: List<String> = listOf("1.0.0 - Initial placeholder release"),
    val error: String? = null
) : MviState

sealed interface UpdateIntent : MviIntent {
    data object Check : UpdateIntent
    data object StartUpdate : UpdateIntent
    data object Dismiss : UpdateIntent
}

sealed interface UpdateEffect : MviEffect {
    data class ShowMessage(val message: String) : UpdateEffect
    data class OpenUrl(val url: String) : UpdateEffect
}
