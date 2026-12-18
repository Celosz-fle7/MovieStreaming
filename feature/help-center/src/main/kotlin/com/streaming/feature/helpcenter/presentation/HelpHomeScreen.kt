package com.streaming.feature.helpcenter.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.designsystem.theme.SurfaceDark

private enum class HelpSection { HOME, FAQ, CONTACT, REPORT }

@Composable
fun HelpHomeScreen(onBack: () -> Unit = {}) {
    var currentSection by remember { mutableStateOf(HelpSection.HOME) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .statusBarsPadding()
            .padding(Spacing.xl),
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            IconButton(
                onClick = {
                    if (currentSection == HelpSection.HOME) onBack()
                    else currentSection = HelpSection.HOME
                }
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = Color.White
                )
            }
            Text(
                text = when (currentSection) {
                    HelpSection.HOME -> "Pusat Bantuan"
                    HelpSection.FAQ -> "FAQ"
                    HelpSection.CONTACT -> "Hubungi Dukungan"
                    HelpSection.REPORT -> "Laporkan Masalah"
                },
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        when (currentSection) {
            HelpSection.HOME -> {
                HelpMenuCard(
                    icon = Icons.Filled.HelpOutline,
                    title = "FAQ",
                    subtitle = "Pertanyaan umum seputar pemutaran, subtitle & update",
                    onClick = { currentSection = HelpSection.FAQ }
                )
                HelpMenuCard(
                    icon = Icons.Filled.SupportAgent,
                    title = "Contact Support",
                    subtitle = "Hubungi tim dukungan untuk kendala akun atau akses",
                    onClick = { currentSection = HelpSection.CONTACT }
                )
                HelpMenuCard(
                    icon = Icons.Filled.BugReport,
                    title = "Report a Problem",
                    subtitle = "Laporkan bug aplikasi, server lambat, atau error video",
                    onClick = { currentSection = HelpSection.REPORT }
                )
            }
            HelpSection.FAQ -> FAQScreen(onBack = { currentSection = HelpSection.HOME })
            HelpSection.CONTACT -> ContactSupportScreen(onBack = { currentSection = HelpSection.HOME })
            HelpSection.REPORT -> ReportProblemScreen(onBack = { currentSection = HelpSection.HOME })
        }
        Spacer(modifier = Modifier.height(Spacing.sm))
    }
}

@Composable
private fun HelpMenuCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(14.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(SurfaceDark)
            .border(1.dp, OutlineDark, shape)
            .clickable(onClick = onClick)
            .padding(Spacing.md),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(PrimaryDark.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = PrimaryDark)
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
