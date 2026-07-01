package com.aibaby.screens.settings

import com.tencent.kuikly.compose.foundation.BorderStroke
import com.tencent.kuikly.compose.foundation.background
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import androidx.compose.runtime.*
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.text.style.TextAlign
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun AboutScreen(onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header (design: detail-header)
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("关于", style = AIBabyType.Title)
        }
        // Content (design: centered about card)
        Column(Modifier.fillMaxWidth().padding(32.dp, 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            // App icon
            Box(Modifier.size(80.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center) {
                Text("🤰", fontSize = 40.sp)
            }
            Spacer(Modifier.height(20.dp))
            // App name
            Text("孕妈伴侣", fontSize = 24.sp, fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp)
            Spacer(Modifier.height(6.dp))
            Text("专业母婴健康管理", fontSize = 14.sp, color = AIBabyColors.TextSecondary)
            Spacer(Modifier.height(24.dp))
            // Info rows (design: key-value pairs)
            Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
                AboutInfoRow("版本", "v1.0.0")
                AboutInfoRow("支持平台", "iOS / Android")
                AboutInfoRow("开发商", "孕妈伴侣团队")
                AboutInfoRow("客服邮箱", "support@yunma.com")
            }
            Spacer(Modifier.height(32.dp))
            // Footer (design: version-info)
            Text("陪伴每一天\n记录宝宝成长每一步",
                fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                textAlign = TextAlign.Center, lineHeight = 1.6.sp)
        }
    }
}

@Composable
private fun AboutInfoRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, fontSize = 14.sp, color = AIBabyColors.TextSecondary)
        Text(value, fontSize = 14.sp, fontFamily = FontFamily.Monospace)
    }
    HorizontalDivider(color = AIBabyColors.Border)
}
