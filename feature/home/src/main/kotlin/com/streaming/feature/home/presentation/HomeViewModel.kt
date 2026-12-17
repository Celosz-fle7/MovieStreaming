package com.streaming.feature.home.presentation

import com.streaming.core.common.result.AppResult
import com.streaming.core.mvi.MviViewModel
import com.streaming.feature.home.domain.GetHomeFeedUseCase
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope

class HomeViewModel(
    private val getHomeFeedUseCase: GetHomeFeedUseCase = GetHomeFeedUseCase()
) : MviViewModel<HomeState, HomeIntent, HomeEffect>(HomeState()) {

    init { dispatch(HomeIntent.Load) }

    override fun reduce(state: HomeState, intent: HomeIntent): HomeState = when (intent) {
        HomeIntent.Load, HomeIntent.Refresh -> {
            loadFeed(state)
        }
        is HomeIntent.OpenContent -> {
            sendEffect(HomeEffect.OpenDetail(intent.id))
            state
        }
    }

    private fun loadFeed(state: HomeState): HomeState {
        viewModelScope.launch {
            when (val result = getHomeFeedUseCase()) {
                is AppResult.Success -> updateState { it.copy(loading = false, sections = result.data, error = null) }
                is AppResult.Error -> updateState { it.copy(loading = false, error = result.error.message) }
                AppResult.Loading -> Unit
            }
        }
        return state.copy(loading = true, error = null)
    }
}
