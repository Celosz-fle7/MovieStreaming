package com.streaming.feature.parentalcontrol.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.streaming.core.designsystem.components.AppButton
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun ParentalPinScreen(onValidated: () -> Unit = {}) {
    var pin by remember { mutableStateOf("") }
    Column(modifier = Modifier.fillMaxSize().padding(Spacing.lg), verticalArrangement = Arrangement.Center) {
        Text(text = "Parental PIN", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = pin,
            onValueChange = { pin = it.filter(Char::isDigit).take(4) },
            label = { Text("4-digit PIN") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        AppButton(text = "Validate", onClick = onValidated, modifier = Modifier.padding(top = Spacing.lg))
    }
}
