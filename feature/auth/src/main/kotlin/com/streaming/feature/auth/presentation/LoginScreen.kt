package com.streaming.feature.auth.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.streaming.core.designsystem.components.AppButton
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit = {}, onRegisterClick: () -> Unit = {}, onForgotPassword: () -> Unit = {}) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    Column(
        modifier = Modifier.fillMaxSize().padding(Spacing.xl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Sign In", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(Spacing.xl))
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(Spacing.sm))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        if (error != null) {
            Text(text = error!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = Spacing.sm))
        }
        Spacer(modifier = Modifier.height(Spacing.lg))
        AppButton(
            text = "Login",
            onClick = {
                if (email.isBlank() || password.isBlank()) error = "Email and password are required"
                else { error = null; onLoginSuccess() }
            },
            modifier = Modifier.fillMaxWidth()
        )
        TextButton(onClick = onForgotPassword) { Text("Forgot password?") }
        TextButton(onClick = onRegisterClick) { Text("Create account") }
    }
}
