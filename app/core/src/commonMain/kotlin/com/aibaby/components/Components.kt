package com.aibaby.components

import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.foundation.background
import com.tencent.kuikly.compose.foundation.border
import com.tencent.kuikly.compose.foundation.clickable
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.shape.CircleShape
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.draw.clip
import com.tencent.kuikly.compose.ui.graphics.Brush
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.text.style.TextOverflow
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.aibaby.theme.AIBabyColors
import com.aibaby.theme.AIBabyShape
import com.aibaby.utils.PlatformUtils

// ═══════════════════════════════════════
// Status bar spacer — uses PlatformUtils for safe-area inset
// ═══════════════════════════════════════
@Composable
fun StatusBar() {
    Spacer(
        modifier = Modifier
            .fillMaxWidth()
            .height(PlatformUtils.statusBarPadding())
            .background(AIBabyColors.Background)
    )
}

// ═══════════════════════════════════════
// Back button — 44x44 circle, surface bg, border
// ═══════════════════════════════════════
@Composable
fun BackBtn(modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(AIBabyColors.Surface)
            .border(1.dp, AIBabyColors.Border, CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text("←", fontSize = 15.sp, fontWeight = FontWeight.Medium, color = AIBabyColors.TextPrimary)
    }
}

// ═══════════════════════════════════════
// Icon button — surface circle with border
// ═══════════════════════════════════════
@Composable
fun IconBtn(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(AIBabyColors.Surface)
            .border(1.dp, AIBabyColors.Border, CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text, fontSize = 18.sp, color = AIBabyColors.TextPrimary)
    }
}

// ═══════════════════════════════════════
// Detail header — centered title, left back btn, optional right btn
// ═══════════════════════════════════════
@Composable
fun DetailHeader(
    title: String,
    onBack: () -> Unit,
    rightContent: (@Composable () -> Unit)? = null
) {
    Box(
        Modifier
            .fillMaxWidth()
            .height(44.dp)
            .background(AIBabyColors.Surface)
            .border(0.5.dp, AIBabyColors.Border)
    ) {
        BackBtn(
            modifier = Modifier.align(Alignment.CenterStart).padding(start = 16.dp),
            onClick = onBack
        )
        Text(
            title,
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium,
            color = AIBabyColors.TextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.align(Alignment.Center).padding(horizontal = 48.dp)
        )
        if (rightContent != null) {
            Box(Modifier.align(Alignment.CenterEnd).padding(end = 16.dp)) {
                rightContent()
            }
        }
    }
}

// ═══════════════════════════════════════
// Section title
// ═══════════════════════════════════════
@Composable
fun SectionTitle(
    title: String,
    modifier: Modifier = Modifier,
    rightLabel: String? = null,
    onRightClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = FontFamily.Serif,
            color = AIBabyColors.TextPrimary
        )
        if (rightLabel != null) {
            Text(
                rightLabel,
                fontSize = 12.sp,
                color = AIBabyColors.TextSecondary,
                modifier = if (onRightClick != null) Modifier.clickable { onRightClick() } else Modifier
            )
        }
    }
}

// ═══════════════════════════════════════
// Standard card wrapper
// ═══════════════════════════════════════
@Composable
fun SurfaceCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val clickMod = if (onClick != null) Modifier.clickable { onClick() } else Modifier
    Column(
        modifier = modifier
            .then(clickMod)
            .background(AIBabyColors.Surface, AIBabyShape.Card)
            .border(1.dp, AIBabyColors.Border, AIBabyShape.Card)
            .padding(14.dp)
    ) {
        content()
    }
}

// ═══════════════════════════════════════
// Module card — icon box + title + subtitle, for 2x2 grids
// ═══════════════════════════════════════
@Composable
fun ModuleCard(
    icon: String,
    title: String,
    subtitle: String,
    iconBg: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    SurfaceCard(modifier = modifier, onClick = onClick) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBg.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text(icon, fontSize = 18.sp)
            }
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = AIBabyColors.TextPrimary)
            Text(subtitle, fontSize = 10.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
        }
    }
}

// ═══════════════════════════════════════
// Badge pill
// ═══════════════════════════════════════
@Composable
fun Badge(
    text: String,
    bg: Color = AIBabyColors.AccentSoft,
    fg: Color = AIBabyColors.Primary,
    modifier: Modifier = Modifier
) {
    Text(
        text,
        fontSize = 10.sp,
        fontFamily = FontFamily.Monospace,
        color = fg,
        modifier = modifier
            .background(bg, AIBabyShape.Pill)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    )
}

// ═══════════════════════════════════════
// Tag pill — for filter chips
// ═══════════════════════════════════════
@Composable
fun Tag(
    text: String,
    active: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    val clickMod = if (onClick != null) Modifier.clickable { onClick() } else Modifier
    Text(
        text,
        fontSize = 13.sp,
        color = if (active) AIBabyColors.Primary else AIBabyColors.TextSecondary,
        fontWeight = if (active) FontWeight.Medium else FontWeight.Normal,
        modifier = modifier
            .then(clickMod)
            .background(
                if (active) AIBabyColors.AccentSoft else Color.Transparent,
                RoundedCornerShape(4.dp)
            )
            .border(
                1.dp,
                if (active) AIBabyColors.Primary else AIBabyColors.Border,
                RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 14.dp, vertical = 6.dp)
    )
}

// ═══════════════════════════════════════
// Reminder row
// ═══════════════════════════════════════
@Composable
fun ReminderRow(
    icon: String,
    iconBg: Color,
    iconFg: Color,
    title: String,
    subtitle: String,
    badge: String,
    badgeBg: Color = AIBabyColors.AccentSoft,
    badgeFg: Color = AIBabyColors.Primary
) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier
                .size(34.dp)
                .clip(RoundedCornerShape(9.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 15.sp)
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = AIBabyColors.TextPrimary)
            Text(subtitle, fontSize = 12.sp, color = AIBabyColors.TextSecondary)
        }
        Badge(badge, badgeBg, badgeFg)
    }
}

// ═══════════════════════════════════════
// User avatar circle
// ═══════════════════════════════════════
@Composable
fun UserAvatar(
    initial: String,
    bg: Color = AIBabyColors.Primary,
    size: Int = 32,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(bg),
        contentAlignment = Alignment.Center
    ) {
        Text(initial, fontSize = (size / 2.5).sp, fontWeight = FontWeight.SemiBold, color = Color.White)
    }
}

// ═══════════════════════════════════════
// Stat card — number + label
// ═══════════════════════════════════════
@Composable
fun StatCard(
    num: String,
    label: String,
    tag: String? = null,
    tagBg: Color? = null,
    tagFg: Color? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(AIBabyColors.Surface, AIBabyShape.CardSm)
            .border(1.dp, AIBabyColors.Border, AIBabyShape.CardSm)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(num, fontSize = 24.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextPrimary)
        Text(label, fontSize = 11.sp, color = AIBabyColors.TextSecondary, modifier = Modifier.padding(top = 2.dp))
        if (tag != null) {
            Badge(
                text = tag,
                bg = tagBg ?: AIBabyColors.AccentSoft,
                fg = tagFg ?: AIBabyColors.Primary,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}

// ═══════════════════════════════════════
// Progress bar
// ═══════════════════════════════════════
@Composable
fun ProgressBar(
    progress: Float, // 0..1
    trackColor: Color = AIBabyColors.Border,
    progressColor: Color = AIBabyColors.Primary,
    height: Int = 4,
    modifier: Modifier = Modifier
) {
    Box(
        modifier
            .fillMaxWidth()
            .height(height.dp)
            .background(trackColor, AIBabyShape.Pill)
    ) {
        Box(
            Modifier
                .fillMaxHeight()
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .background(progressColor, AIBabyShape.Pill)
        )
    }
}

// ═══════════════════════════════════════
// Forum mini post — compact post preview
// ═══════════════════════════════════════
@Composable
fun ForumMiniPost(
    avatar: String,
    avatarBg: Color,
    name: String,
    time: String,
    content: String,
    onClick: () -> Unit
) {
    SurfaceCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            UserAvatar(avatar, avatarBg, 22)
            Spacer(Modifier.width(8.dp))
            Text(name, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = AIBabyColors.TextPrimary)
            Spacer(Modifier.weight(1f))
            Text(time, fontSize = 9.sp, color = AIBabyColors.TextSecondary)
        }
        Text(
            content,
            fontSize = 12.sp,
            color = AIBabyColors.TextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

// ═══════════════════════════════════════
// Info card with gradient image + body
// ═══════════════════════════════════════
@Composable
fun InfoCard(
    category: String,
    categoryColor: Color,
    title: String,
    date: String,
    tag: String,
    tagBg: Color = AIBabyColors.AccentSoft,
    tagFg: Color = AIBabyColors.Primary,
    gradientStart: Color = AIBabyColors.Primary.copy(alpha = 0.18f),
    gradientEnd: Color = AIBabyColors.Primary.copy(alpha = 0.05f),
    icon: String = "📄",
    onClick: () -> Unit
) {
    SurfaceCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(
                    Brush.linearGradient(listOf(gradientStart, gradientEnd))
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 32.sp)
        }
        Column(Modifier.padding(top = 12.dp)) {
            Text(
                category,
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                letterSpacing = 0.06.sp,
                color = categoryColor
            )
            Text(
                title,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.TextPrimary,
                modifier = Modifier.padding(top = 4.dp, bottom = 6.dp)
            )
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(date, fontSize = 11.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
                Badge(tag, tagBg, tagFg)
            }
        }
    }
}

// ═══════════════════════════════════════
// Forum post card — full post in list
// ═══════════════════════════════════════
@Composable
fun ForumPostCard(
    avatar: String,
    avatarBg: Color,
    userName: String,
    time: String,
    badge: String? = null,
    badgeBg: Color = AIBabyColors.AccentSoft,
    badgeFg: Color = AIBabyColors.Primary,
    title: String,
    excerpt: String,
    likes: String,
    replies: String,
    views: String,
    onClick: () -> Unit
) {
    SurfaceCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            UserAvatar(avatar, avatarBg, 32)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(userName, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = AIBabyColors.TextPrimary)
                Text(time, fontSize = 10.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
            }
            Spacer(Modifier.weight(1f))
            if (badge != null) {
                Badge(badge, badgeBg, badgeFg)
            }
        }
        Text(
            title,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = AIBabyColors.TextPrimary,
            modifier = Modifier.padding(top = 10.dp, bottom = 8.dp)
        )
        Text(
            excerpt,
            fontSize = 12.sp,
            color = AIBabyColors.TextSecondary,
            modifier = Modifier.padding(bottom = 10.dp)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text(likes, fontSize = 11.sp, color = AIBabyColors.TextSecondary)
            Text(replies, fontSize = 11.sp, color = AIBabyColors.TextSecondary)
            Text(views, fontSize = 11.sp, color = AIBabyColors.TextSecondary)
        }
    }
}
