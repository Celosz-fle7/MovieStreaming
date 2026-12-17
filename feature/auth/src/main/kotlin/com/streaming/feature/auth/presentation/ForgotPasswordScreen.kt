package com.streaming.feature.auth.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.streaming.core.designsystem.components.AppButton
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun ForgotPasswordScreen(onBack: () -> Unit = {}) {
    var email by remember { mutableStateOf("") }
    Column(modifier = Modifier.fillMaxSize().padding(Spacing.xl), verticalArrangement = Arrangement.Center) {
        Text(text = "Reset Password", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(Spacing.lg))
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(Spacing.lg))
        AppButton(text = "Send Reset Link", onClick = onBack, modifier = Modifier.fillMaxWidth())
    }
}
