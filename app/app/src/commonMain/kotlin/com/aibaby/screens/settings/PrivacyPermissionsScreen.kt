package com.aibaby.screens.settings

import com.tencent.kuikly.compose.foundation.BorderStroke
import com.tencent.kuikly.compose.foundation.background
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import androidx.compose.runtime.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun PrivacyPermissionsScreen(onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header (design: detail-header)
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("隐私权限", style = AIBabyType.Title)
        }
        Column(Modifier.padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(8.dp))
            // Notification permission (design: settings-row with status + button)
            Card(shape = AIBabyShape.Card,
                colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)) {
                Column(Modifier.fillMaxWidth()) {
                    Row(Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(32.dp).background(Color(0xFF4A85B0).copy(alpha = 0.15f), RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center) { Text("🔔", fontSize = 16.sp) }
                        Spacer(Modifier.width(12.dp))
                        Text("通知推送", fontSize = 14.sp, modifier = Modifier.weight(1f))
                        Text("已开启", fontSize = 13.sp, color = AIBabyColors.Primary)
                    }
                    HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(horizontal = 16.dp))
                    OutlinedButton(onClick = { }, modifier = Modifier.fillMaxWidth().padding(16.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.5.dp, AIBabyColors.Primary),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = AIBabyColors.Primary)) {
                        Text("开启系统通知权限", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            // Photo permission (design: settings-row with status + button)
            Card(shape = AIBabyShape.Card,
                colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)) {
                Column(Modifier.fillMaxWidth()) {
                    Row(Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(32.dp).background(AIBabyColors.Primary.copy(alpha = 0.12f), RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center) { Text("🖼", fontSize = 16.sp) }
                        Spacer(Modifier.width(12.dp))
                        Text("照片访问", fontSize = 14.sp, modifier = Modifier.weight(1f))
                        Text("已授权", fontSize = 13.sp, color = AIBabyColors.Primary)
                    }
                    HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(horizontal = 16.dp))
                    OutlinedButton(onClick = { }, modifier = Modifier.fillMaxWidth().padding(16.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.5.dp, AIBabyColors.Primary),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = AIBabyColors.Primary)) {
                        Text("开启相册访问权限", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}
