package com.streaming.feature.mylist.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class MyListState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface MyListIntent : MviIntent {
    data object Load : MyListIntent
    data object Retry : MyListIntent
}

sealed interface MyListEffect : MviEffect {
    data class Navigate(val route: String) : MyListEffect
    data class ShowError(val message: String) : MyListEffect
}
