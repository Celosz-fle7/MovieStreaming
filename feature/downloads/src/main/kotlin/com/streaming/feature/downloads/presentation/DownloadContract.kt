package com.streaming.feature.downloads.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class DownloadItem(val id: String, val title: String, val progress: Int = 0, val state: String = "queued")

data class DownloadState(
    val loading: Boolean = false,
    val items: List<DownloadItem> = emptyList(),
    val storageUsedMb: Long = 0L,
    val error: String? = null
) : MviState

sealed interface DownloadIntent : MviIntent {
    data object Load : DownloadIntent
    data class Start(val id: String, val title: String) : DownloadIntent
    data class Pause(val id: String) : DownloadIntent
    data class Delete(val id: String) : DownloadIntent
}

sealed interface DownloadEffect : MviEffect {
    data class ShowMessage(val message: String) : DownloadEffect
}
