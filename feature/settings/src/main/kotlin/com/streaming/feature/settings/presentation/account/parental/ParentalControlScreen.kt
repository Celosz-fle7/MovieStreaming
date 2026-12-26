package com.streaming.feature.settings.presentation.account.parental

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.designsystem.theme.SurfaceDark
import com.streaming.core.network.newtv.AppSettingsStore
import com.streaming.feature.settings.presentation.components.SettingsBanner
import com.streaming.feature.settings.presentation.components.SettingsSection
import com.streaming.feature.settings.presentation.components.SettingsToggleRow

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ParentalControlScreen(onBack: () -> Unit = {}) {
    val context = LocalContext.current
    LaunchedEffect(Unit) { AppSettingsStore.init(context) }
    val settings by AppSettingsStore.settings.collectAsState()
    var pinInput by remember(settings.parentalPin) { mutableStateOf(settings.parentalPin) }
    val ratingOptions = listOf("SU", "13+", "17+", "18+")

    Scaffold(
        containerColor = BackgroundDark,
        topBar = {
            TopAppBar(
                title = { Text("Kontrol Orang Tua", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Kembali", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BackgroundDark)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {
            SettingsBanner(
                title = "Kontrol Orang Tua",
                subtitle = "Batasi akses berdasarkan batas usia & PIN 4 digit lokal",
                icon = Icons.Filled.Shield
            )

            SettingsSection("Status Proteksi") {
                SettingsToggleRow(
                    title = "Aktifkan Kontrol Orang Tua",
                    description = if (settings.parentalEnabled) "Aktif · Batas usia ${settings.parentalMaxRating}" else "Nonaktif",
                    checked = settings.parentalEnabled,
                    onCheckedChange = { enabled ->
                        if (enabled && settings.parentalPin.length != 4) {
                            Toast.makeText(context, "Atur PIN 4 digit terlebih dahulu", Toast.LENGTH_SHORT).show()
                        } else {
                            AppSettingsStore.updateParentalEnabled(enabled)
                        }
                    }
                )
            }

            SettingsSection("Batas Usia Maksimum") {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm),
                    modifier = Modifier.padding(Spacing.sm)
                ) {
                    ratingOptions.forEach { rating ->
                        val selected = rating == settings.parentalMaxRating
                        Text(
                            text = rating,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(if (selected) PrimaryDark else SurfaceDark)
                                .border(1.dp, if (selected) PrimaryDark else OutlineDark, RoundedCornerShape(50))
                                .clickable { AppSettingsStore.updateParentalMaxRating(rating) }
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            SettingsSection("PIN Kontrol (4 Digit)") {
                Column(
                    modifier = Modifier.padding(Spacing.sm),
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    OutlinedTextField(
                        value = pinInput,
                        onValueChange = { raw ->
                            pinInput = raw.filter { it.isDigit() }.take(4)
                        },
                        label = { Text("PIN 4 Digit") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            if (pinInput.length == 4) {
                                AppSettingsStore.updateParentalPin(pinInput)
                                Toast.makeText(context, "PIN Kontrol Orang Tua disimpan", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "PIN harus terdiri dari 4 angka", Toast.LENGTH_SHORT).show()
                            }
                        },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryDark),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Simpan PIN", color = Color.White, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
