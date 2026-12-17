package com.streaming.platform.tv.settings

import androidx.compose.runtime.Composable
import com.streaming.platform.tv.navigation.rememberTvFocusRestoration
import com.streaming.platform.tv.navigation.TvFocusManager

@Composable
fun rememberTvSettingsFocus(): TvFocusManager = rememberTvFocusRestoration()