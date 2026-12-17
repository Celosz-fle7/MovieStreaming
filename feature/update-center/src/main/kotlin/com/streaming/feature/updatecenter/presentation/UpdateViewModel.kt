package com.streaming.feature.updatecenter.presentation

import androidx.lifecycle.viewModelScope
import com.streaming.core.mvi.MviViewModel
import com.streaming.feature.updatecenter.domain.CheckAppUpdateUseCase
import kotlinx.coroutines.launch

class UpdateViewModel(
    private val checkAppUpdate: CheckAppUpdateUseCase = CheckAppUpdateUseCase()
) : MviViewModel<UpdateState, UpdateIntent, UpdateEffect>(UpdateState()) {

    override fun reduce(state: UpdateState, intent: UpdateIntent): UpdateState = when (intent) {
        UpdateIntent.Check -> state.copy(loading = true, error = null)
        UpdateIntent.StartUpdate -> state.copy(downloading = true, progress = 0)
        UpdateIntent.Dismiss -> state.copy(error = null)
    }

    fun checkUpdate(currentVersionCode: Int, currentVersionName: String) {
        updateState {
            it.copy(
                loading = true,
                error = null,
                currentVersionCode = currentVersionCode,
                currentVersionName = currentVersionName
            )
        }
        viewModelScope.launch {
            val latest = checkAppUpdate()
            updateState { current ->
                if (latest == null) {
                    current.copy(loading = false, error = "Gagal memeriksa pembaruan. Periksa koneksi internet.")
                } else {
                    current.copy(
                        loading = false,
                        latest = latest,
                        updateAvailable = latest.versionCode > currentVersionCode,
                        error = null
                    )
                }
            }
        }
    }

    fun startUpdate() {
        val latest = state.value.latest
        val url = latest?.apkUrl.orEmpty()
        if (url.isBlank()) {
            sendEffect(UpdateEffect.ShowMessage("Tautan pembaruan belum tersedia"))
            return
        }
        updateState { it.copy(downloading = true, progress = 0) }
        sendEffect(UpdateEffect.OpenUrl(url))
        updateState { it.copy(downloading = false) }
    }

    fun dismiss() {
        dispatch(UpdateIntent.Dismiss)
    }
}
