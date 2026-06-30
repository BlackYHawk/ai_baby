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
fun GrowthDetailScreen(onBack: () -> Unit = {}) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("体重", "身高", "头围")

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("生长曲线", style = AIBabyType.Title)
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tabs.forEachIndexed { index, tab ->
                val isActive = index == selectedTab
                Box(Modifier.background(if (isActive) AIBabyColors.Primary else AIBabyColors.Surface, RoundedCornerShape(1000.dp))
                    .clickable { selectedTab = index }.padding(horizontal = 14.dp, vertical = 6.dp)) {
                    Text(tab, style = AIBabyType.Meta, color = if (isActive) AIBabyColors.OnPrimary else AIBabyColors.TextSecondary)
                }
            }
        }
        Card(Modifier.fillMaxWidth().padding(20.dp), shape = AIBabyShape.Card,
            colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
            border = BorderStroke(1.dp, AIBabyColors.Border)) {
            Box(Modifier.fillMaxWidth().height(200.dp).padding(16.dp), contentAlignment = Alignment.Center) {
                Text("图表区域", style = AIBabyType.Body, color = AIBabyColors.TextSecondary)
            }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Card(Modifier.weight(1f), shape = AIBabyShape.Card,
                colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)) {
                Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("8.5", style = AIBabyType.Title, color = AIBabyColors.Primary)
                    Text("kg", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                }
            }
            Card(Modifier.weight(1f), shape = AIBabyShape.Card,
                colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)) {
                Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("72", style = AIBabyType.Title, color = AIBabyColors.Primary)
                    Text("cm", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                }
            }
            Card(Modifier.weight(1f), shape = AIBabyShape.Card,
                colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)) {
                Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("45", style = AIBabyType.Title, color = AIBabyColors.Primary)
                    Text("cm", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                }
            }
        }
    }
}
