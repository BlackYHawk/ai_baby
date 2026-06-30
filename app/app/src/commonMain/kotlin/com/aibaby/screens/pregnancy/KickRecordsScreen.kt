package com.aibaby.screens.pregnancy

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
fun KickRecordsScreen(onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }; Spacer(Modifier.width(12.dp)); Text("胎动历史", style = AIBabyType.Title)
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Text("今天", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) { Text("共 0 次胎动", style = AIBabyType.BodyStrong) }
                }
            }
            item {
                Text("昨天", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) { Text("共 8 次胎动", style = AIBabyType.BodyStrong) }
                }
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}
