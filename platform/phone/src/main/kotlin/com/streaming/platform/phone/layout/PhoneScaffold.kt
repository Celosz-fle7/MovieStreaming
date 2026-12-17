package com.streaming.platform.phone.layout

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun PhoneScaffold(content: @Composable () -> Unit) {
    Scaffold(modifier = Modifier.fillMaxSize()) { _ -> content() }
}