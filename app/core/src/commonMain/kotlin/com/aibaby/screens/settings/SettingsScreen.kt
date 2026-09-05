package com.aibaby.screens.settings

import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import androidx.compose.runtime.*
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun SettingsScreen(
    onBack: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onNavigateToPrivacy: () -> Unit = {},
    onNavigateToAbout: () -> Unit = {},
    onNavigateToPrivacyPermissions: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {

        // Header
        Box(
            Modifier.fillMaxWidth().padding(start = 16.dp, end = 20.dp, top = 8.dp)
        ) {
            BackBtn(onClick = onBack)
            Text("设置", fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.TextPrimary,
                modifier = Modifier.align(Alignment.Center).padding(horizontal = 48.dp))
        }

        LazyColumn(
            Modifier.fillMaxSize().padding(top = 8.dp),
            contentPadding = PaddingValues(bottom = 28.dp)
        ) {
            // User card
            item {
                Column(Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                    Row(
                        Modifier.fillMaxWidth()
                            .background(AIBabyColors.Surface, RoundedCornerShape(14.dp))
                            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(14.dp))
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        UserAvatar("晴", AIBabyColors.Primary, 36)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("晓晴", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = AIBabyColors.TextPrimary)
                            Text("138****8888", fontSize = 12.sp, color = AIBabyColors.TextSecondary)
                        }
                        Text("›", fontSize = 16.sp, color = AIBabyColors.TextSecondary)
                    }
                }
            }

            // Appearance - theme color dots
            item {
                Column(Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                    SettingsSectionTitle("外观")
                    Spacer(Modifier.height(8.dp))
                    Row(
                        Modifier.fillMaxWidth()
                            .background(AIBabyColors.Surface, RoundedCornerShape(14.dp))
                            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(14.dp))
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("主题色", fontSize = 12.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ThemeDot(Color(0xFF7DA870), active = true)
                            ThemeDot(Color(0xFFC96442))
                            ThemeDot(Color(0xFFD97757))
                            ThemeDot(Color(0xFF6A9FB5))
                            ThemeDot(Color(0xFFB07098))
                            ThemeDot(Color(0xFF5E8FD4))
                        }
                    }
                }
            }

            // Pregnancy management
            item {
                Column(Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                    SettingsSectionTitle("孕期管理")
                    Spacer(Modifier.height(8.dp))
                    SurfaceCard {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("📊", fontSize = 18.sp)
                            Spacer(Modifier.width(8.dp))
                            Text("孕期结束归档", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AIBabyColors.TextPrimary)
                        }
                        Text("宝宝出生后，可将孕期记录归档并切换至宝宝成长模式",
                            fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                            modifier = Modifier.padding(vertical = 8.dp))
                        Button(
                            onClick = onLogout,
                            modifier = Modifier.fillMaxWidth().height(44.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)
                        ) {
                            Text("结束孕期，转为宝宝成长", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            // General settings
            item {
                Column(Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                    SettingsSectionTitle("通用")
                    Spacer(Modifier.height(8.dp))
                    Column(
                        Modifier.fillMaxWidth()
                            .background(AIBabyColors.Surface, RoundedCornerShape(14.dp))
                            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(14.dp))
                    ) {
                        SettingsRow("🔔", "隐私权限", AIBabyColors.BlueSoft, AIBabyColors.BlueText, onNavigateToPrivacyPermissions)
                        SettingsRow("📄", "隐私政策", AIBabyColors.AccentSoft, AIBabyColors.Primary, onNavigateToPrivacy)
                        SettingsRow("ℹ️", "关于孕妈伴侣", AIBabyColors.GoldSoft, AIBabyColors.Gold, onNavigateToAbout, extra = "v1.0")
                    }
                }
            }

            // Logout
            item {
                Box(Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                    Button(
                        onClick = onLogout,
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = Color(0xFFB53333)
                        ),
                        border = BorderStroke(1.dp, Color(0x40B53333))
                    ) {
                        Text("退出登录", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsSectionTitle(title: String) {
    Text(title, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = AIBabyColors.TextPrimary)
}

@Composable
private fun SettingsRow(
    icon: String,
    label: String,
    iconBg: Color,
    iconFg: Color,
    onClick: () -> Unit,
    extra: String? = null
) {
    Row(
        Modifier.fillMaxWidth().clickable { onClick() }.padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(32.dp)
                .background(iconBg, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 15.sp)
        }
        Spacer(Modifier.width(12.dp))
        Text(label, fontSize = 14.sp, color = AIBabyColors.TextPrimary, modifier = Modifier.weight(1f))
        if (extra != null) {
            Text(extra, fontSize = 13.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
            Spacer(Modifier.width(6.dp))
        }
        Text("›", fontSize = 16.sp, color = AIBabyColors.TextSecondary)
    }
}

@Composable
private fun ThemeDot(color: Color, active: Boolean = false) {
    Box(
        Modifier
            .size(28.dp)
            .background(color, RoundedCornerShape(14.dp))
            .then(
                if (active) Modifier.border(2.dp, AIBabyColors.TextPrimary, RoundedCornerShape(14.dp))
                else Modifier
            )
    )
}
