package com.aibaby.screens.forum

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.lazy.LazyRow
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun ForumScreen(
    onBack: () -> Unit = {},
    onNavigateToDetail: (String) -> Unit = {},
    onNavigateToPost: () -> Unit = {}
) {
    val tags = listOf("全部", "#好孕分享", "#排卵备孕", "#体温记录", "#疑问解答")
    var selectedTag by remember { mutableStateOf(0) }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        DetailHeader("论坛", onBack)

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // Stats
            item {
                Row(
                    Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatCard("1.2k", "帖子总数", modifier = Modifier.weight(1f))
                    StatCard("3.8k", "回复总数", modifier = Modifier.weight(1f))
                    StatCard("486", "在线姐妹", modifier = Modifier.weight(1f))
                }
            }

            // Category tabs
            item {
                LazyRow(
                    Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(tags.size) { index ->
                        Tag(tags[index], active = selectedTag == index) { selectedTag = index }
                    }
                }
            }

            // Post list
            item {
                Column(Modifier.padding(horizontal = 20.dp, vertical = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ForumPostCard(
                        avatar = "晴", avatarBg = AIBabyColors.Primary,
                        userName = "备孕小达人", time = "5分钟前",
                        badge = "好孕分享",
                        title = "姐妹们，我备孕3个月终于好孕了！分享一下我的经验",
                        excerpt = "从备孕开始就用排卵试纸，每天固定时间测体温...",
                        likes = "♡ 328", replies = "💬 326回复", views = "👁 1.2k浏览",
                        onClick = { onNavigateToDetail("1") }
                    )

                    ForumPostCard(
                        "月", Color(0xFFE8A0B4), "小月月", "2小时前",
                        "排卵备孕", Color(0x22F0C8D8), Color(0xFFC07080),
                        "排卵试纸一直弱阳怎么回事？",
                        "备孕第二个月了，这个月试纸一直都是淡淡的...",
                        "♡ 89", "💬 142回复", "👁 876浏览"
                    ) { onNavigateToDetail("2") }

                    ForumPostCard(
                        "林", Color(0xFF7DA870), "林医生", "官方认证",
                        "专家", Color(0x227DA870), Color(0xFF4A8050),
                        "【科普】备孕前检查，这些项目必须做！",
                        "TORCH检查、血常规、尿常规、白带常规...",
                        "♡ 2.1k", "💬 89回复", "👁 5.6k浏览"
                    ) { onNavigateToDetail("3") }

                    ForumPostCard(
                        "雅", Color(0xFF9A7FD4), "雅雅mm", "昨天",
                        "疑问解答", Color(0x229A7FD4), Color(0xFF7050A0),
                        "老公不配合做孕前检查，怎么说服他？",
                        "让老公去检查精子质量他总说工作忙...",
                        "♡ 456", "💬 203回复", "👁 2.3k浏览"
                    ) { onNavigateToDetail("4") }
                }
            }
        }

        // FAB
        Box(Modifier.fillMaxSize()) {
            Box(
                Modifier
                    .align(Alignment.BottomEnd)
                    .padding(20.dp)
                    .size(56.dp)
                    .background(AIBabyColors.Primary, RoundedCornerShape(28.dp))
                    .clickable { onNavigateToPost() },
                contentAlignment = Alignment.Center
            ) {
                Text("+", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}
