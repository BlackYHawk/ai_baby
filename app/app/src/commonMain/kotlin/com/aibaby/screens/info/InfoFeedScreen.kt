package com.aibaby.screens.info

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.lazy.LazyRow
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
        // Header
        Box(Modifier.fillMaxWidth().padding(start = 16.dp, end = 20.dp, top = 8.dp)) {
            BackBtn(onClick = onBack)
            Text("健康资讯", fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.TextPrimary,
                modifier = Modifier.align(Alignment.Center).padding(horizontal = 48.dp))
            Text("🔍", fontSize = 18.sp, modifier = Modifier.align(Alignment.CenterEnd))
        }

        // Tab bar
        LazyRow(
            Modifier.fillMaxWidth().padding(vertical = 8.dp),
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(tabs.size) { index ->
                Tag(tabs[index], active = selectedTab == index) { selectedTab = index }
            }
        }

        // Article list
        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Box(Modifier.padding(horizontal = 20.dp)) {
                    InfoCard(
                        category = "孕期护理", categoryColor = AIBabyColors.Primary,
                        title = "孕28周：进入孕晚期，这些变化是正常的",
                        date = "5月6日", tag = "孕期护理",
                        onClick = {}
                    )
                }
            }
            item {
                Box(Modifier.padding(horizontal = 20.dp)) {
                    InfoCard(
                        category = "宝宝喂养", categoryColor = AIBabyColors.BlueText,
                        title = "0-6个月纯母乳喂养的正确姿势与常见问题",
                        date = "5月5日", tag = "宝宝喂养",
                        gradientStart = Color(0x2D2196F3), gradientEnd = Color(0x0D2196F3),
                        tagBg = AIBabyColors.BlueSoft, tagFg = AIBabyColors.BlueText,
                        onClick = {}
                    )
                }
            }
            item {
                Box(Modifier.padding(horizontal = 20.dp)) {
                    InfoCard(
                        category = "健康科普", categoryColor = AIBabyColors.Gold,
                        title = "宝宝疫苗接种时间表：一类 vs 二类怎么选",
                        date = "5月4日", tag = "健康科普",
                        gradientStart = Color(0x2DFF9800), gradientEnd = Color(0x0DFF9800),
                        tagBg = AIBabyColors.GoldSoft, tagFg = AIBabyColors.Gold,
                        onClick = {}
                    )
                }
            }
        }
    }
}
