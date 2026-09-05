package com.aibaby.screens.auth

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.TextStyle
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.text.input.ImeAction
import com.tencent.kuikly.compose.ui.text.input.KeyboardType
import com.tencent.kuikly.compose.foundation.text.KeyboardOptions
import com.tencent.kuikly.compose.ui.text.style.TextAlign
import com.tencent.kuikly.compose.ui.unit.*
import com.tencent.kuikly.compose.foundation.text.BasicTextField
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun LoginScreen(
    onLogin: (phone: String, code: String) -> Unit = { _, _ -> },
    onNavigateToRegister: () -> Unit = {},
    onBack: () -> Unit = {},
    onWechatLogin: () -> Unit = {},
    onAgreement: (title: String, url: String) -> Unit = { _, _ -> }
) {
    var phone by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }
    var countdown by remember { mutableStateOf(0) }   // 发送验证码后的倒计时（秒）
    val scope = rememberCoroutineScope()

    // 点击“发送验证码”：触发 60s 倒计时，期间按钮显示剩余秒数并禁用
    fun sendCode() {
        if (countdown > 0 || phone.length < 11) return
        countdown = 60
        scope.launch {
            while (countdown > 0) {
                delay(1000)
                countdown -= 1
            }
        }
    }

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
            // 手机号输入
            LoginField(
                label = "手机号",
                value = phone,
                onValueChange = { phone = it.filter { ch -> ch.isDigit() }.take(11) },
                placeholder = "请输入手机号",
                keyboardType = KeyboardType.Phone
            )
            Spacer(Modifier.height(14.dp))

            // 验证码输入 + 发送按钮
            Text(
                "验证码",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.TextSecondary,
                fontFamily = FontFamily.Monospace,
                letterSpacing = 0.04.sp,
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                BasicTextField(
                    value = code,
                    onValueChange = { code = it.filter { ch -> ch.isDigit() }.take(4) },
                    modifier = Modifier
                        .weight(1f)
                        .background(AIBabyColors.Surface, RoundedCornerShape(12.dp))
                        .border(1.dp, AIBabyColors.Border, RoundedCornerShape(12.dp))
                        .padding(horizontal = 14.dp, vertical = 13.dp),
                    textStyle = TextStyle(fontSize = 15.sp, color = AIBabyColors.TextPrimary),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    ),
                    singleLine = true,
                    decorationBox = { inner ->
                        Box(Modifier.fillMaxWidth()) {
                            if (code.isEmpty()) {
                                Text("请输入验证码", fontSize = 15.sp, color = AIBabyColors.TextSecondary)
                            }
                            inner()
                        }
                    }
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    if (countdown > 0) "${countdown}s 后重发" else "发送验证码",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (countdown > 0) AIBabyColors.TextSecondary else AIBabyColors.Primary,
                    modifier = Modifier.clickable { if (countdown == 0) sendCode() }
                )
            }

            Spacer(Modifier.height(24.dp))

            // 提交（手机号 + 验证码登录）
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

            // 微信登录（APP 接入微信 SDK，小程序接入 wx.login）
            Button(
                onClick = onWechatLogin,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.WechatGreen)
            ) {
                Text("微信登录", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        // Footer: 协议链接
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text("登录即表示同意 ", fontSize = 13.sp, color = AIBabyColors.TextSecondary)
            Text(
                "《用户协议》",
                fontSize = 13.sp,
                color = AIBabyColors.Primary,
                modifier = Modifier.clickable { onAgreement("用户协议", "https://www.baidu.com") }
            )
            Text(" 和 ", fontSize = 13.sp, color = AIBabyColors.TextSecondary)
            Text(
                "《隐私政策》",
                fontSize = 13.sp,
                color = AIBabyColors.Primary,
                modifier = Modifier.clickable { onAgreement("隐私政策", "https://www.baidu.com") }
            )
        }
    }
}

/**
 * 带标签的可编辑输入框（基于 BasicTextField）。
 * 通过 onValueChange 自行过滤非法字符与长度，无需依赖框架的 maxLength。
 */
@Composable
private fun LoginField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardType: KeyboardType,
    modifier: Modifier = Modifier
) {
    Column(modifier) {
        Text(
            label,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = AIBabyColors.TextSecondary,
            fontFamily = FontFamily.Monospace,
            letterSpacing = 0.04.sp,
            modifier = Modifier.padding(bottom = 6.dp)
        )
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .background(AIBabyColors.Surface, RoundedCornerShape(12.dp))
                .border(1.dp, AIBabyColors.Border, RoundedCornerShape(12.dp))
                .padding(horizontal = 14.dp, vertical = 13.dp),
            textStyle = TextStyle(fontSize = 15.sp, color = AIBabyColors.TextPrimary),
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType,
                imeAction = ImeAction.Done
            ),
            singleLine = true,
            decorationBox = { inner ->
                Box(Modifier.fillMaxWidth()) {
                    if (value.isEmpty()) {
                        Text(placeholder, fontSize = 15.sp, color = AIBabyColors.TextSecondary)
                    }
                    inner()
                }
            }
        )
    }
}
