package com.aibaby.screens.auth

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.text.style.TextAlign
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun LoginScreen(
    onLogin: (phone: String, code: String) -> Unit = { _, _ -> },
    onNavigateToRegister: () -> Unit = {},
    onBack: () -> Unit = {},
    onWechatLogin: () -> Unit = {}
) {
    var phone by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header
        Row(Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("手机号登录", fontSize = 22.sp, fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp)
        }
        // Form
        Column(Modifier.padding(24.dp, 20.dp)) {
            // Phone input
            Text("手机号", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                letterSpacing = 0.04.sp, modifier = Modifier.padding(bottom = 6.dp))
            Box(Modifier.fillMaxWidth().background(AIBabyColors.Surface, RoundedCornerShape(12.dp))
                .border(1.5.dp, AIBabyColors.Border, RoundedCornerShape(12.dp))
                .padding(horizontal = 14.dp, vertical = 12.dp)) {
                Text(phone.ifEmpty { "请输入手机号" },
                    fontSize = 15.sp, color = if (phone.isEmpty()) AIBabyColors.TextSecondary else AIBabyColors.TextPrimary)
            }
            Spacer(Modifier.height(14.dp))
            // Code input
            Text("验证码", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                letterSpacing = 0.04.sp, modifier = Modifier.padding(bottom = 6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.weight(1f).background(AIBabyColors.Surface, RoundedCornerShape(12.dp))
                    .border(1.5.dp, AIBabyColors.Border, RoundedCornerShape(12.dp))
                    .padding(horizontal = 14.dp, vertical = 12.dp)) {
                    Text(code.ifEmpty { "请输入验证码" },
                        fontSize = 15.sp, color = if (code.isEmpty()) AIBabyColors.TextSecondary else AIBabyColors.TextPrimary)
                }
                Spacer(Modifier.width(10.dp))
                Button(onClick = { }, shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) {
                    Text("发送验证码", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
            }
            Spacer(Modifier.height(20.dp))
            // Submit button
            Button(onClick = { onLogin(phone, code) }, modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) {
                Text("验证并登录", fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(vertical = 2.dp))
            }
            // Divider
            Row(Modifier.fillMaxWidth().padding(vertical = 20.dp),
                verticalAlignment = Alignment.CenterVertically) {
                HorizontalDivider(Modifier.weight(1f), color = AIBabyColors.Border)
                Text("  或  ", fontSize = 12.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
                HorizontalDivider(Modifier.weight(1f), color = AIBabyColors.Border)
            }
            // WeChat button
            Button(onClick = onWechatLogin, modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF07C160))) {
                Text("微信登录", fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(vertical = 2.dp))
            }
        }
        // Footer
        Text("登录即表示同意 《用户协议》 和 《隐私政策》",
            fontSize = 13.sp, color = AIBabyColors.TextSecondary,
            textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(20.dp, 24.dp, 28.dp))
    }
}
