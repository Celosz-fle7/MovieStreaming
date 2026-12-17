package com.streaming.feature.home.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class HomeItem(val id: String, val title: String, val subtitle: String = "", val badge: String? = null)
data class HomeSection(val title: String, val items: List<HomeItem>)

data class HomeState(
    val loading: Boolean = false,
    val heroTitle: String = "Featured Movie",
    val heroSubtitle: String = "Trending this week",
    val sections: List<HomeSection> = emptyList(),
    val error: String? = null
) : MviState

sealed interface HomeIntent : MviIntent {
    data object Load : HomeIntent
    data object Refresh : HomeIntent
    data class OpenContent(val id: String) : HomeIntent
}

sealed interface HomeEffect : MviEffect {
    data class OpenDetail(val contentId: String) : HomeEffect
}
