package com.aibaby.screens.settings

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
fun AboutScreen(onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("关于我们", style = AIBabyType.Title)
        }
        Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(40.dp))
            Box(Modifier.size(80.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center) { Text("🤰", style = AIBabyType.Display) }
            Spacer(Modifier.height(16.dp))
            Text("孕妈伴侣", style = AIBabyType.Title)
            Text("v1.0.0", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
            Spacer(Modifier.height(24.dp))
            Text("科学孕育，安心陪伴", style = AIBabyType.Body, color = AIBabyColors.TextSecondary)
            Text("从备孕到育儿，一站式健康管理平台", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
            Spacer(Modifier.height(40.dp))
            Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)) {
                Column(Modifier.fillMaxWidth()) {
                    AboutRow("用户协议") {}
                    HorizontalDivider(color = AIBabyColors.Border)
                    AboutRow("隐私政策") {}
                    HorizontalDivider(color = AIBabyColors.Border)
                    AboutRow("联系我们") {}
                }
            }
        }
    }
}

@Composable
private fun AboutRow(label: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable { onClick() }.padding(14.dp, 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = AIBabyType.Body)
        Text(">", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
    }
}
