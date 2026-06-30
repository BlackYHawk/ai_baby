package com.aibaby.screens.pregnancy

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.grid.GridCells
import com.tencent.kuikly.compose.foundation.lazy.grid.LazyVerticalGrid
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun PregnancyPhotosScreen(onBack: () -> Unit = {}, onAdd: () -> Unit = {}) {
    Box(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        Column(Modifier.fillMaxSize()) {
            StatusBar()
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically) { IconBtn("←") { onBack() }; Spacer(Modifier.width(12.dp)); Text("孕期照片", style = AIBabyType.Title) }
                Text("+ 添加", color = AIBabyColors.Primary, modifier = Modifier.clickable { onAdd() }.padding(8.dp))
            }
            LazyVerticalGrid(columns = GridCells.Fixed(3), modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                items(6) {
                    Box(Modifier.aspectRatio(1f).background(AIBabyColors.Surface, RoundedCornerShape(6.dp)).clickable { },
                        contentAlignment = Alignment.Center) { Text("+", style = AIBabyType.Title, color = AIBabyColors.TextSecondary) }
                }
            }
        }
    }
}
