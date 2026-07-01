package com.aibaby.screens.pregnancy

import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.grid.GridCells
import com.tencent.kuikly.compose.foundation.lazy.grid.LazyVerticalGrid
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

@Composable
fun PregnancyPhotosScreen(onBack: () -> Unit = {}, onAdd: () -> Unit = {}) {
    Box(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        Column(Modifier.fillMaxSize()) {
            StatusBar()
            // Header (design: detail-header)
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically) {
                IconBtn("←") { onBack() }
                Spacer(Modifier.width(12.dp))
                Text("孕期照片", style = AIBabyType.Title)
            }
            // Filter pills (design: pill + tag)
            Row(Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("全部 28张", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.Primary,
                    modifier = Modifier.background(AIBabyColors.Primary.copy(alpha = 0.12f), RoundedCornerShape(999.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp))
                Text("第28周", fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                    modifier = Modifier.background(AIBabyColors.Surface, RoundedCornerShape(999.dp))
                        .border(1.dp, AIBabyColors.Border, RoundedCornerShape(999.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp))
            }
            // Photo grid (design: photo-grid with 3 columns)
            LazyVerticalGrid(columns = GridCells.Fixed(3),
                modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)) {
                items(9) {
                    Box(Modifier.aspectRatio(1f).background(AIBabyColors.Surface, RoundedCornerShape(6.dp)).clickable { },
                        contentAlignment = Alignment.Center) {
                        Text("📷", fontSize = 20.sp, color = AIBabyColors.TextSecondary)
                    }
                }
            }
        }
        // FAB (design: fab-preg-photos)
        Box(Modifier.align(Alignment.BottomEnd).padding(24.dp)
            .size(56.dp).background(AIBabyColors.Primary, RoundedCornerShape(50))
            .clickable { onAdd() }, contentAlignment = Alignment.Center) {
            Text("+", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
        }
    }
}
