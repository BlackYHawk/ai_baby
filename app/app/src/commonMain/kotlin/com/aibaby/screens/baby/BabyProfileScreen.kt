package com.aibaby.screens.baby

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun BabyProfileScreen(onBack: () -> Unit = {}, onEdit: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Text("宝宝档案", style = AIBabyType.Title)
            Text("编辑", color = AIBabyColors.Primary, modifier = Modifier.clickable { onEdit() }.padding(8.dp))
        }
        Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(80.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(1000.dp)),
                contentAlignment = Alignment.Center) { Text("👶", style = AIBabyType.Title) }
            Spacer(Modifier.height(12.dp))
            Text("小豆豆", style = AIBabyType.Title)
            Text("2025-06-15 · 男", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
            Spacer(Modifier.height(20.dp))
            Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)) {
                Column(Modifier.fillMaxWidth().padding(16.dp)) {
                    ProfileRow("出生日期", "2025-06-15")
                    HorizontalDivider(color = AIBabyColors.Border)
                    ProfileRow("性别", "男")
                    HorizontalDivider(color = AIBabyColors.Border)
                    ProfileRow("出生体重", "3.2 kg")
                    HorizontalDivider(color = AIBabyColors.Border)
                    ProfileRow("出生身高", "50 cm")
                }
            }
        }
    }
}

@Composable
private fun ProfileRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = AIBabyType.Body, color = AIBabyColors.TextSecondary)
        Text(value, style = AIBabyType.BodyStrong)
    }
}
