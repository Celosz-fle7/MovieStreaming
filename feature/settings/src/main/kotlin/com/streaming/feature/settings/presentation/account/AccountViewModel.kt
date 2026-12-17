package com.streaming.feature.settings.presentation.account

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviViewModel

class AccountViewModel : MviViewModel<AccountState, AccountIntent, MviEffect>(AccountState()) {
    override fun reduce(state: AccountState, intent: AccountIntent): AccountState = when (intent) {
        is AccountIntent.OpenSection -> {
            sendEffect(MviEffect.ShowMessageEffect(intent.id))
            state
        }
    }
}
