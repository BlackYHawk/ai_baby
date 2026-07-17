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
        // Header: back button + title
        Row(
            Modifier.fillMaxWidth().padding(start = 20.dp, top = 8.dp, end = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BackBtn(onClick = onBack)
            Spacer(Modifier.width(12.dp))
            Text(
                "手机号登录",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif,
                letterSpacing = (-0.02).sp,
                color = AIBabyColors.TextPrimary
            )
        }

        // Form
        Column(Modifier.padding(horizontal = 24.dp, vertical = 20.dp)) {
            // Phone input group
            InputGroup(label = "手机号") {
                InputField(value = phone, placeholder = "请输入手机号")
            }
            Spacer(Modifier.height(14.dp))

            // Code input group
            InputGroup(label = "验证码") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    InputField(value = code, placeholder = "请输入验证码", modifier = Modifier.weight(1f))
                    Spacer(Modifier.width(10.dp))
                    Text(
                        "发送验证码",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = AIBabyColors.Primary,
                        modifier = Modifier.clickable { }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Submit
            Button(
                onClick = { onLogin(phone, code) },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)
            ) {
                Text("验证并登录", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            }

            // Divider
            Row(
                Modifier.fillMaxWidth().padding(vertical = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(Modifier.weight(1f), color = AIBabyColors.Border)
                Text(
                    "  或  ",
                    fontSize = 12.sp,
                    color = AIBabyColors.TextSecondary,
                    fontFamily = FontFamily.Monospace
                )
                HorizontalDivider(Modifier.weight(1f), color = AIBabyColors.Border)
            }

            // WeChat
            Button(
                onClick = onWechatLogin,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.WechatGreen)
            ) {
                Text("微信登录", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        // Footer
        Text(
            "登录即表示同意 《用户协议》 和 《隐私政策》",
            fontSize = 13.sp,
            color = AIBabyColors.TextSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 24.dp)
        )
    }
}

@Composable
private fun InputGroup(label: String, content: @Composable () -> Unit) {
    Column {
        Text(
            label,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = AIBabyColors.TextSecondary,
            fontFamily = FontFamily.Monospace,
            letterSpacing = 0.04.sp,
            modifier = Modifier.padding(bottom = 6.dp)
        )
        content()
    }
}

@Composable
private fun InputField(value: String, placeholder: String, modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .background(AIBabyColors.Surface, RoundedCornerShape(12.dp))
            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(12.dp))
            .padding(horizontal = 14.dp, vertical = 13.dp)
    ) {
        Text(
            value.ifEmpty { placeholder },
            fontSize = 15.sp,
            color = if (value.isEmpty()) AIBabyColors.TextSecondary else AIBabyColors.TextPrimary
        )
    }
}
