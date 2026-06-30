package com.aibaby.screens.preconception

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun BBTScreen(onBack: () -> Unit = {}, onAdd: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Row(verticalAlignment = Alignment.CenterVertically) { IconBtn("←") { onBack() }; Spacer(Modifier.width(12.dp)); Text("基础体温", style = AIBabyType.Title) }
            Text("+ 添加", color = AIBabyColors.Primary, modifier = Modifier.clickable { onAdd() }.padding(8.dp))
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("暂无体温记录", style = AIBabyType.Body, color = AIBabyColors.TextSecondary)
                        Text("每天早晨测量基础体温并记录", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                    }
                }
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}
