package com.streaming.feature.mylist.presentation

class MyListReducer {
    fun reduce(state: MyListState, intent: MyListIntent): MyListState = when (intent) {
        MyListIntent.Load, MyListIntent.Retry -> state.copy(loading = true)
    }
}
