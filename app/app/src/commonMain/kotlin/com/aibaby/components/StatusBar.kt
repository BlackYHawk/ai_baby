package com.aibaby.components

import com.tencent.kuikly.compose.foundation.layout.Spacer
import com.tencent.kuikly.compose.foundation.layout.fillMaxWidth
import com.tencent.kuikly.compose.foundation.layout.height
import com.tencent.kuikly.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.ui.Modifier
import com.aibaby.utils.PlatformUtils

/**
 * 状态栏安全区占位组件
 * 不绘制系统内容，仅提供安全区间距
 * 小程序模式下额外预留胶囊按钮右侧间距
 */
@Composable
fun StatusBar() {
    Spacer(
        modifier = Modifier
            .fillMaxWidth()
            .height(PlatformUtils.statusBarPadding())
            .padding(end = PlatformUtils.capsuleEndPadding())
    )
}
