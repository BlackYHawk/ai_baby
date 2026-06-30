package com.aibaby.screens.auth

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.style.TextAlign
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun RegisterScreen(
    onRegister: (phone: String, code: String) -> Unit = { _, _ -> },
    onNavigateToLogin: () -> Unit = {},
    onBack: () -> Unit = {},
    onWechatLogin: () -> Unit = {}
) {
    var phone by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("注册", style = AIBabyType.Title)
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
            Text("注册", style = AIBabyType.BodyStrong, color = AIBabyColors.TextPrimary,
                modifier = Modifier.weight(1f).padding(vertical = 10.dp))
            Text("登录", style = AIBabyType.Body, color = AIBabyColors.TextSecondary,
                modifier = Modifier.weight(1f).padding(vertical = 10.dp).clickable { onNavigateToLogin() })
        }
        HorizontalDivider(color = AIBabyColors.Border)

        Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SimpleTextField("手机号", phone)
            Row(verticalAlignment = Alignment.CenterVertically) {
                SimpleTextField("验证码", code, Modifier.weight(1f))
                Spacer(Modifier.width(8.dp))
                Button(onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) {
                    Text("发送验证码", fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(4.dp))
            Button(onClick = { onRegister(phone, code) }, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) {
                Text("注册")
            }
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                HorizontalDivider(Modifier.weight(1f), color = AIBabyColors.Border)
                Text("  或  ", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                HorizontalDivider(Modifier.weight(1f), color = AIBabyColors.Border)
            }
            Button(onClick = onWechatLogin, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF07C160))) {
                Text("微信登录")
            }
            Text("登录即表示同意《用户协议》和《隐私政策》",
                style = AIBabyType.Meta, color = AIBabyColors.TextSecondary,
                modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        }
    }
}
