package com.streaming.core.testing

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher

object TestUtilities {
    fun testDispatcher(): TestDispatcher = StandardTestDispatcher()
    fun mainDispatcherForTest(): TestDispatcher = StandardTestDispatcher()
}
