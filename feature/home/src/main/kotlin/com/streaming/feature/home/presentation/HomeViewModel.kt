package com.streaming.feature.home.presentation

import androidx.lifecycle.viewModelScope
import com.streaming.core.common.result.AppResult
import com.streaming.core.mvi.MviViewModel
import com.streaming.core.network.newtv.NewTvSession
import com.streaming.feature.home.domain.GetHomeFeedUseCase
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getHomeFeedUseCase: GetHomeFeedUseCase = GetHomeFeedUseCase()
) : MviViewModel<HomeState, HomeIntent, HomeEffect>(
    HomeState(
        selectedProviderId = NewTvSession.ott,
        selectedTabId = NewTvSession.activeHomeTab
    )
) {

    init {
        val key = cacheKey(NewTvSession.ott, NewTvSession.activeHomeTab)
        val cached = homeFeedCache[key]
        if (cached != null) {
            updateState { current ->
                current.copy(
                    loading = false,
                    providers = cached.providers,
                    heroItems = cached.heroItems,
                    sectionsByTab = cached.sectionsByTab,
                    error = null
                )
            }
        } else {
            dispatch(HomeIntent.Load)
        }
    }

    override fun reduce(state: HomeState, intent: HomeIntent): HomeState = when (intent) {
        HomeIntent.Load -> loadFeed(state, forceRefresh = false)
        HomeIntent.Refresh -> loadFeed(state, forceRefresh = true)
        is HomeIntent.SelectProvider -> {
            NewTvSession.ott = intent.providerId
            val next = state.copy(selectedProviderId = intent.providerId)
            loadFeed(next, forceRefresh = false)
        }
        is HomeIntent.SelectTab -> {
            NewTvSession.activeHomeTab = intent.tabId
            val next = state.copy(selectedTabId = intent.tabId)
            loadFeed(next, forceRefresh = false)
        }
        is HomeIntent.OpenContent -> {
            sendEffect(HomeEffect.OpenDetail(intent.id))
            state
        }
    }

    private fun loadFeed(state: HomeState, forceRefresh: Boolean): HomeState {
        val providerId = state.selectedProviderId
        val tabId = state.selectedTabId
        val key = cacheKey(providerId, tabId)
        val cached = if (!forceRefresh) homeFeedCache[key] else null
        if (cached != null) {
            return state.copy(
                loading = false,
                providers = cached.providers,
                heroItems = cached.heroItems,
                sectionsByTab = cached.sectionsByTab,
                error = null
            )
        }
        val hasExistingContent = state.sectionsByTab.isNotEmpty()
        viewModelScope.launch {
            when (val result = getHomeFeedUseCase(providerId, tabId)) {
                is AppResult.Success -> {
                    homeFeedCache[key] = result.data
                    updateState { current ->
                        current.copy(
                            loading = false,
                            providers = result.data.providers,
                            heroItems = result.data.heroItems,
                            sectionsByTab = result.data.sectionsByTab,
                            error = null
                        )
                    }
                }
                is AppResult.Error -> updateState {
                    it.copy(loading = false, error = result.error.message)
                }
                AppResult.Loading -> Unit
            }
        }
        // Stale-while-revalidate: keep existing content visible while fetching new provider/tab
        return state.copy(loading = !hasExistingContent, error = null)
    }

    companion object {
        private val homeFeedCache = mutableMapOf<String, HomeFeed>()
        private fun cacheKey(providerId: String, tabId: String) = "$providerId:$tabId"
    }
}
