package com.streaming.platform.shared

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.streaming.core.network.newtv.NewTvClient
import com.streaming.core.network.newtv.NewTvSession
import kotlinx.coroutines.launch

@Composable
fun OtpGate(content: @Composable () -> Unit) {
    val client = remember { NewTvClient() }
    val scope = rememberCoroutineScope()
    var visible by remember { mutableStateOf(!NewTvSession.hasToken()) }
    var otp by remember { mutableStateOf("111111") }
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    content()

    if (visible) {
        AlertDialog(
            onDismissRequest = { },
            title = { Text(text = "Verifikasi OTP") },
            text = {
                Column {
                    Text(
                        text = "Masukkan kode OTP untuk membuat sesi baru dari server.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    OutlinedTextField(
                        value = otp,
                        onValueChange = { otp = it.filter { ch -> ch.isDigit() }.take(6) },
                        singleLine = true,
                        label = { Text("Kode OTP") },
                        placeholder = { Text("111111") },
                        enabled = !loading,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (error != null) {
                        Text(
                            text = error ?: "",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    enabled = !loading && otp.isNotBlank(),
                    onClick = {
                        loading = true
                        error = null
                        scope.launch {
                            val result = client.requestOtp(otp.trim())
                            loading = false
                            if (result.ok && result.token != null) {
                                NewTvSession.token = result.token
                                visible = false
                            } else {
                                error = result.message ?: "Kode OTP ditolak server"
                            }
                        }
                    }
                ) {
                    Text(if (loading) "Memproses..." else "Kirim")
                }
            },
            dismissButton = {
                TextButton(
                    enabled = !loading,
                    onClick = { visible = false }
                ) {
                    Text("Lewati")
                }
            }
        )
    }
}
