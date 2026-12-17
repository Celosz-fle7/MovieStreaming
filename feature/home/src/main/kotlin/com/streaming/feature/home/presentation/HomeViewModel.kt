package com.streaming.feature.home.presentation

import androidx.lifecycle.viewModelScope
import com.streaming.core.common.result.AppResult
import com.streaming.core.mvi.MviViewModel
import com.streaming.core.network.newtv.NewTvSession
import com.streaming.feature.home.domain.GetHomeFeedUseCase
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getHomeFeedUseCase: GetHomeFeedUseCase = GetHomeFeedUseCase()
) : MviViewModel<HomeState, HomeIntent, HomeEffect>(HomeState()) {

    init { dispatch(HomeIntent.Load) }

    override fun reduce(state: HomeState, intent: HomeIntent): HomeState = when (intent) {
        HomeIntent.Load, HomeIntent.Refresh -> loadFeed(state)
        is HomeIntent.SelectProvider -> {
            NewTvSession.ott = intent.providerId
            val next = state.copy(selectedProviderId = intent.providerId)
            loadFeed(next)
        }
        is HomeIntent.SelectTab -> {
            val next = state.copy(selectedTabId = intent.tabId)
            loadFeed(next)
        }
        is HomeIntent.OpenContent -> {
            sendEffect(HomeEffect.OpenDetail(intent.id))
            state
        }
    }

    private fun loadFeed(state: HomeState): HomeState {
        val providerId = state.selectedProviderId
        val tabId = state.selectedTabId
        viewModelScope.launch {
            when (val result = getHomeFeedUseCase(providerId, tabId)) {
                is AppResult.Success -> updateState { current ->
                    current.copy(
                        loading = false,
                        providers = result.data.providers,
                        heroItems = result.data.heroItems,
                        sectionsByTab = result.data.sectionsByTab,
                        error = null
                    )
                }
                is AppResult.Error -> updateState {
                    it.copy(loading = false, error = result.error.message)
                }
                AppResult.Loading -> Unit
            }
        }
        return state.copy(loading = true, error = null)
    }
}
