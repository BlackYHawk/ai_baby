package com.aibaby.screens.settings

import com.tencent.kuikly.compose.foundation.BorderStroke
import com.tencent.kuikly.compose.foundation.background
import com.tencent.kuikly.compose.foundation.border
import com.tencent.kuikly.compose.foundation.clickable
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import androidx.compose.runtime.*
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.aibaby.components.*
import com.aibaby.theme.*
import com.aibaby.utils.PlatformUtils

@Composable
fun SettingsScreen(
    onBack: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onNavigateToPrivacy: () -> Unit = {},
    onNavigateToAbout: () -> Unit = {},
    onNavigateToPrivacyPermissions: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    var selectedTheme by remember { mutableStateOf(AIBabyColors.Primary) }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        // Header (design: settings-header)
        Row(Modifier.fillMaxWidth().padding(
            start = PlatformUtils.horizontalPadding(),
            end = PlatformUtils.endPadding() + PlatformUtils.headerEndPadding(),
            top = 8.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("设置", fontSize = 26.sp, fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp)
        }
        LazyColumn(Modifier.fillMaxSize()
            .padding(start = PlatformUtils.horizontalPadding(), end = PlatformUtils.endPadding()),
            verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // User card (design: settings-logged-in / settings-user-card)
            item {
                Card(shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Row(Modifier.fillMaxWidth().clickable { onNavigateToProfile() }.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(52.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(50))
                            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(50)),
                            contentAlignment = Alignment.Center) {
                            Text("晴", fontSize = 18.sp, fontFamily = FontFamily.Serif, color = AIBabyColors.Primary)
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text("晓晴", fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                                fontFamily = FontFamily.Serif, modifier = Modifier.padding(bottom = 3.dp))
                            Text("138****8888", fontSize = 12.sp, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary)
                        }
                        Text("›", fontSize = 16.sp, color = AIBabyColors.TextSecondary)
                    }
                }
            }
            // Theme section (design: 外观 section with theme dots)
            item {
                Column {
                    Text("外观", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                        color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                        letterSpacing = 0.06.sp, modifier = Modifier.padding(bottom = 8.dp))
                    Card(shape = AIBabyShape.Card,
                        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                        border = BorderStroke(1.dp, AIBabyColors.Border)) {
                        Column(Modifier.padding(16.dp)) {
                            Text("主题色", fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                                fontFamily = FontFamily.Monospace, modifier = Modifier.padding(bottom = 10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                val themeColors = listOf(
                                    Color(0xFF7DA870), Color(0xFFC96442), Color(0xFFD97757),
                                    Color(0xFF6A9FB5), Color(0xFFB07098), Color(0xFF5E8FD4)
                                )
                                themeColors.forEach { color ->
                                    Box(Modifier.size(28.dp).background(color, RoundedCornerShape(50))
                                        .border(
                                            if (color == selectedTheme) 2.5.dp else 0.dp,
                                            AIBabyColors.TextPrimary,
                                            RoundedCornerShape(50)
                                        )
                                        .clickable { selectedTheme = color }
                                    )
                                }
                            }
                        }
                    }
                }
            }
            // General section (design: 通用 section)
            item {
                Column {
                    Text("通用", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                        color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                        letterSpacing = 0.06.sp, modifier = Modifier.padding(bottom = 8.dp))
                    Card(shape = AIBabyShape.Card,
                        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                        border = BorderStroke(1.dp, AIBabyColors.Border)) {
                        Column {
                            SettingsRow("🔔", "隐私权限", "", Color(0xFF4A85B0)) { onNavigateToPrivacyPermissions() }
                            HorizontalDivider(color = AIBabyColors.Border)
                            SettingsRow("📖", "隐私政策", "", AIBabyColors.Primary) { onNavigateToPrivacy() }
                            HorizontalDivider(color = AIBabyColors.Border)
                            SettingsRow("ℹ️", "关于孕妈伴侣", "v1.0", Color(0xFFB08010)) { onNavigateToAbout() }
                        }
                    }
                }
            }
            // Logout (design: btn-logout)
            item {
                OutlinedButton(onClick = onLogout, modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFB53333)),
                    border = BorderStroke(1.dp, Color(0xFFB53333).copy(alpha = 0.25f))) {
                    Text("退出登录", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}

@Composable
private fun SettingsRow(icon: String, label: String, value: String, iconBg: Color, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable { onClick() }.padding(14.dp, 16.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(32.dp).background(iconBg.copy(alpha = 0.15f), RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center) { Text(icon, fontSize = 16.sp) }
        Spacer(Modifier.width(12.dp))
        Text(label, fontSize = 14.sp, modifier = Modifier.weight(1f))
        if (value.isNotEmpty()) {
            Text(value, fontSize = 13.sp, color = AIBabyColors.TextSecondary)
            Spacer(Modifier.width(4.dp))
        }
        Text("›", fontSize = 14.sp, color = AIBabyColors.TextSecondary)
    }
}
