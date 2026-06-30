package com.aibaby.screens.settings

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun SettingsScreen(
    onBack: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header
        Row(Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("设置", fontSize = 26.sp, fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp)
        }

        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)) {
            // User card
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
            // General section
            item {
                Column {
                    Text("通用", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                        color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                        letterSpacing = 0.06.sp, modifier = Modifier.padding(bottom = 8.dp))
                    Card(shape = AIBabyShape.Card,
                        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                        border = BorderStroke(1.dp, AIBabyColors.Border)) {
                        Column {
                            SettingsRow("🔔", "隐私权限", "", Color(0xFF4A85B0)) {}
                            HorizontalDivider(color = AIBabyColors.Border)
                            SettingsRow("📖", "隐私政策", "", AIBabyColors.Primary) {}
                            HorizontalDivider(color = AIBabyColors.Border)
                            SettingsRow("ℹ️", "关于孕妈伴侣", "v1.0", Color(0xFFB08010)) {}
                        }
                    }
                }
            }
            // Logout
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
