package com.streaming.feature.home.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.streaming.core.designsystem.components.LoadingShimmer
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun HomeLoading() {
    LoadingShimmer(modifier = Modifier.padding(horizontal = Spacing.lg))
}
