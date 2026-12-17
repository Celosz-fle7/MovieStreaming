package com.streaming.feature.updatecenter.presentation

import com.streaming.core.mvi.MviViewModel
import com.streaming.feature.updatecenter.domain.CheckAppUpdateUseCase

class UpdateViewModel(
    private val checkAppUpdate: CheckAppUpdateUseCase = CheckAppUpdateUseCase()
) : MviViewModel<UpdateState, UpdateIntent, UpdateEffect>(UpdateState()) {
    override fun reduce(state: UpdateState, intent: UpdateIntent): UpdateState = when (intent) {
        UpdateIntent.Check -> {
            val latest = checkAppUpdate()
            state.copy(
                loading = false,
                latest = latest,
                updateAvailable = latest.versionCode > state.currentVersionCode,
                error = null
            )
        }
        UpdateIntent.StartUpdate -> {
            sendEffect(UpdateEffect.ShowMessage("Placeholder update started"))
            state.copy(downloading = false, progress = 0)
        }
        UpdateIntent.Dismiss -> state.copy(error = null)
    }
}
