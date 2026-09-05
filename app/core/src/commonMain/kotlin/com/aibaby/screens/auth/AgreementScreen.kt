package com.aibaby.screens.auth

import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.shape.CircleShape
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.aibaby.components.DetailHeader
import com.aibaby.theme.AIBabyColors

/**
 * 协议/隐私政策展示页。
 * 当前 Kuikly 框架无内置 WebView，先用百度首页作为占位替代；
 * 后续接入 WebView 后，可在此页面内嵌加载对应的协议 URL。
 */
@Composable
fun AgreementScreen(
    title: String,
    url: String,
    onBack: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        DetailHeader(title = title, onBack = onBack)

        Column(
            Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "（暂用百度首页替代）",
                fontSize = 14.sp,
                color = AIBabyColors.TextSecondary
            )
            Spacer(Modifier.height(14.dp))
            Text(url, fontSize = 13.sp, color = AIBabyColors.Primary)
            Spacer(Modifier.height(28.dp))

            // 百度首页视觉占位
            Box(
                Modifier.size(64.dp)
                    .background(AIBabyColors.Primary.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("百", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = AIBabyColors.Primary)
            }
            Spacer(Modifier.height(12.dp))
            Text(
                "百度一下，你就知道",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = AIBabyColors.TextPrimary
            )
        }
    }
}
