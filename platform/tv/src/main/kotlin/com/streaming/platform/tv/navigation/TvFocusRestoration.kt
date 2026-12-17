package com.streaming.platform.tv.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

@Composable
fun rememberTvFocusRestoration(): TvFocusManager = remember { TvFocusManager() }
