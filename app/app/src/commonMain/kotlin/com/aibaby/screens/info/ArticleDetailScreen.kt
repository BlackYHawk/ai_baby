package com.aibaby.screens.info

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
fun ArticleDetailScreen(articleId: String = "", onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Text("文章详情", style = AIBabyType.Title)
            Text("分享", style = AIBabyType.Meta, color = AIBabyColors.Primary, modifier = Modifier.padding(8.dp))
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
            item {
                Box(Modifier.fillMaxWidth().height(180.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(18.dp)))
                Spacer(Modifier.height(16.dp))
                Text("孕期护理", style = AIBabyType.Meta, color = AIBabyColors.Primary)
                Spacer(Modifier.height(8.dp))
                Text("孕晚期注意事项：准妈妈必知的10件事", style = AIBabyType.Title)
                Spacer(Modifier.height(8.dp))
                Text("2025年12月15日 · 阅读 5 分钟", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                Spacer(Modifier.height(20.dp))
                Text("进入孕晚期（28周以后），准妈妈的身体会发生很多变化。以下是你需要特别注意的10件事：", style = AIBabyType.Body)
                Spacer(Modifier.height(12.dp))
                Text("1. 数胎动", style = AIBabyType.BodyStrong)
                Text("每天固定时间数胎动，正常情况下2小时内应有10次以上胎动。", style = AIBabyType.Body)
                Spacer(Modifier.height(12.dp))
                Text("2. 控制体重", style = AIBabyType.BodyStrong)
                Text("孕晚期每周体重增加不宜超过0.5kg，整个孕期增重建议在12.5kg左右。", style = AIBabyType.Body)
                Spacer(Modifier.height(12.dp))
                Text("3. 适当运动", style = AIBabyType.BodyStrong)
                Text("散步、孕妇瑜伽等轻度运动有助于分娩准备，但要避免剧烈运动。", style = AIBabyType.Body)
                Spacer(Modifier.height(28.dp))
            }
        }
    }
}
