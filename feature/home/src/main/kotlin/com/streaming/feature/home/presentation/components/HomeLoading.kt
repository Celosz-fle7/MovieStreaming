package com.streaming.feature.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.ShimmerBox
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun HomeLoading() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.xl),
        verticalArrangement = Arrangement.spacedBy(Spacing.lg)
    ) {
        ShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp),
            shape = RoundedCornerShape(26.dp)
        )
        repeat(2) {
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.md)) {
                ShimmerBox(
                    modifier = Modifier.height(22.dp).fillMaxWidth(0.42f),
                    shape = RoundedCornerShape(8.dp)
                )
                Row(horizontalArrangement = Arrangement.spacedBy(Spacing.md)) {
                    repeat(3) {
                        ShimmerBox(modifier = Modifier.height(186.dp).weight(1f))
                    }
                }
            }
            Spacer(modifier = Modifier.height(2.dp))
        }
    }
}
