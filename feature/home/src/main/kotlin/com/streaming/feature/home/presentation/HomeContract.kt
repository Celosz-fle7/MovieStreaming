package com.streaming.feature.home.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

enum class HomeSectionLayout { POSTER, LANDSCAPE }

data class HomeItem(
    val id: String,
    val title: String,
    val subtitle: String = "",
    val badge: String? = null,
    val imageUrl: String = "",
    val rating: String = "",
    val year: String = "",
    val genres: List<String> = emptyList(),
    val overview: String = "",
    val progress: Float? = null,
    val episodeInfo: String? = null
)

data class HomeSection(
    val title: String,
    val items: List<HomeItem>,
    val layout: HomeSectionLayout = HomeSectionLayout.POSTER
)

data class HomeProvider(val id: String, val name: String, val imageUrl: String)
data class HomeTab(val id: String, val label: String)

data class HomeFeed(
    val providers: List<HomeProvider>,
    val sectionsByTab: Map<String, List<HomeSection>>,
    val heroItems: List<HomeItem> = emptyList()
)

data class HomeState(
    val loading: Boolean = false,
    val providers: List<HomeProvider> = emptyList(),
    val tabs: List<HomeTab> = listOf(
        HomeTab("all", "All"),
        HomeTab("show", "TV Series"),
        HomeTab("movie", "Movie")
    ),
    val selectedProviderId: String = "nf",
    val selectedTabId: String = "all",
    val heroItems: List<HomeItem> = emptyList(),
    val sectionsByTab: Map<String, List<HomeSection>> = emptyMap(),
    val error: String? = null
) : MviState

sealed interface HomeIntent : MviIntent {
    data object Load : HomeIntent
    data object Refresh : HomeIntent
    data class SelectProvider(val providerId: String) : HomeIntent
    data class SelectTab(val tabId: String) : HomeIntent
    data class OpenContent(val id: String) : HomeIntent
}

sealed interface HomeEffect : MviEffect {
    data class OpenDetail(val contentId: String) : HomeEffect
}
