package com.aibaby.screens.preconception

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun PreconceptionScreen(
    onBack: () -> Unit = {},
    onNavigateToOvulation: () -> Unit = {},
    onNavigateToBBT: () -> Unit = {},
    onNavigateToIntimacy: () -> Unit = {},
    onNavigateToCheckupPre: () -> Unit = {},
    onNavigateToArticles: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("备孕调理", style = AIBabyType.Title)
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = com.tencent.kuikly.compose.ui.graphics.Color(0xFF4A8050))) {
                    Column(Modifier.padding(20.dp)) {
                        Text("备孕助手", style = AIBabyType.Title, color = com.tencent.kuikly.compose.ui.graphics.Color.White)
                        Spacer(Modifier.height(4.dp))
                        Text("科学备孕，好孕自然来", style = AIBabyType.Body, color = com.tencent.kuikly.compose.ui.graphics.Color.White.copy(alpha = 0.8f))
                    }
                }
            }
            item {
                SectionHeader("功能模块")
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ModuleEntry("排卵追踪", com.tencent.kuikly.compose.ui.graphics.Color(0xFF4A8050), Modifier.weight(1f), onNavigateToOvulation)
                        ModuleEntry("基础体温", com.tencent.kuikly.compose.ui.graphics.Color(0xFFC07080), Modifier.weight(1f), onNavigateToBBT)
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ModuleEntry("同房记录", com.tencent.kuikly.compose.ui.graphics.Color(0xFF7050A0), Modifier.weight(1f), onNavigateToIntimacy)
                        ModuleEntry("孕前检查", com.tencent.kuikly.compose.ui.graphics.Color(0xFF4A85B0), Modifier.weight(1f), onNavigateToCheckupPre)
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ModuleEntry("备孕文章", com.tencent.kuikly.compose.ui.graphics.Color(0xFFB08010), Modifier.weight(1f), onNavigateToArticles)
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}

@Composable
private fun ModuleEntry(label: String, iconColor: com.tencent.kuikly.compose.ui.graphics.Color, modifier: Modifier, onClick: () -> Unit) {
    Card(modifier = modifier.clickable { onClick() }, shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(40.dp).background(iconColor.copy(alpha = 0.15f), RoundedCornerShape(11.dp)),
                contentAlignment = Alignment.Center) { Text(label.first().toString(), style = AIBabyType.BodyStrong, color = iconColor) }
            Spacer(Modifier.width(10.dp))
            Text(label, style = AIBabyType.BodyStrong)
        }
    }
}
