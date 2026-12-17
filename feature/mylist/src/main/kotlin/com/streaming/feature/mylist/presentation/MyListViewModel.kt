package com.streaming.feature.mylist.presentation

import com.streaming.core.mvi.MviViewModel

class MyListViewModel : MviViewModel<MyListState, MyListIntent, MyListEffect>(MyListState()) {
    override fun reduce(state: MyListState, intent: MyListIntent): MyListState = when (intent) {
        MyListIntent.Load, MyListIntent.Retry -> state.copy(loading = true, error = null)
    }
}
