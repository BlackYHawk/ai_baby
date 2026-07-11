package com.aibaby.screens.info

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
fun InfoFeedScreen(onBack: () -> Unit = {}) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("推荐", "孕期护理", "宝宝喂养", "健康科普", "早教启蒙")

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        // Header matching design: back + 健康资讯 + search
        Row(Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("健康资讯", fontSize = 26.sp, fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp)
            Spacer(Modifier.weight(1f))
            IconBtn("🔍") { /* search action */ }
        }
        // Tabs
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            tabs.forEachIndexed { i, label ->
                val isActive = i == selectedTab
                Box(Modifier.background(
                    if (isActive) AIBabyColors.Primary else AIBabyColors.Surface,
                    RoundedCornerShape(999.dp)
                ).clickable { selectedTab = i }.padding(horizontal = 14.dp, vertical = 6.dp)) {
                    Text(label, fontSize = 13.sp, color = if (isActive) Color.White else AIBabyColors.TextSecondary)
                }
            }
        }
        // Article list
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                ArticleCard("孕期护理", "孕28周：进入孕晚期，这些变化是正常的",
                    "5月6日", Color(0xFFCF6A5F), AIBabyColors.Primary)
            }
            item {
                ArticleCard("宝宝喂养", "0-6个月纯母乳喂养的正确姿势与常见问题",
                    "5月5日", Color(0xFF4A85B0), Color(0xFF4A85B0))
            }
            item {
                ArticleCard("健康科普", "宝宝疫苗接种时间表：一类 vs 二类怎么选",
                    "5月4日", Color(0xFFB08010), Color(0xFFB08010))
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}

@Composable
private fun ArticleCard(category: String, title: String, date: String, bgColor: Color, tagColor: Color) {
    Card(shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)) {
        Column {
            Box(Modifier.fillMaxWidth().height(110.dp)
                .background(bgColor.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) {
                Text("📖", fontSize = 40.sp, color = bgColor.copy(alpha = 0.5f))
            }
            Column(Modifier.padding(12.dp, 14.dp)) {
                Text(category, fontSize = 10.sp, fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.06.sp, color = tagColor,
                    modifier = Modifier.padding(bottom = 4.dp))
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
                    lineHeight = 1.3.sp, modifier = Modifier.padding(bottom = 8.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(date, fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary)
                    Pill(category, if (tagColor == AIBabyColors.Primary) PillStyle.Accent else PillStyle.Info)
                }
            }
        }
    }
}
