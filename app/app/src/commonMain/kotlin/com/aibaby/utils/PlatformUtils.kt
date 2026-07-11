package com.aibaby.utils

import com.tencent.kuikly.compose.ui.unit.Dp
import com.tencent.kuikly.compose.ui.unit.dp

/**
 * 平台工具类，用于处理不同平台的UI差异
 */
object PlatformUtils {
    // 平台类型
    enum class Platform {
        APP,        // 原生APP (Android/iOS)
        MINI_APP,   // 小程序 (微信/支付宝等)
        WEB,        // H5网页
        UNKNOWN
    }

    // 当前平台（默认为APP）
    private var currentPlatform: Platform = Platform.APP

    /**
     * 设置当前平台
     */
    fun setPlatform(platform: Platform) {
        currentPlatform = platform
    }

    /**
     * 获取当前平台
     */
    fun getPlatform(): Platform = currentPlatform

    /**
     * 判断是否是小程序
     */
    fun isMiniApp(): Boolean = currentPlatform == Platform.MINI_APP

    /**
     * 判断是否是原生APP
     */
    fun isApp(): Boolean = currentPlatform == Platform.APP

    /**
     * 判断是否是H5
     */
    fun isWeb(): Boolean = currentPlatform == Platform.WEB

    /**
     * 获取水平内边距（左侧）
     * APP和小程序左侧内边距一致，均为20dp
     */
    fun horizontalPadding(): Dp = 20.dp

    /**
     * 获取右侧内边距
     * 小程序右侧需要额外的87dp胶囊按钮空间，替代普通右侧内边距
     * 对应设计稿 --nav-right: max(16px, 88px) (WX模式)
     */
    fun endPadding(): Dp = if (isMiniApp()) 87.dp else 20.dp

    /**
     * 获取头部右侧按钮区域的内边距
     * 小程序需要更大的右侧内边距以避免与胶囊按钮重叠
     * 对应设计稿 --nav-right-safe
     */
    fun headerEndPadding(): Dp = 0.dp

    /**
     * 获取状态栏高度
     */
    fun statusBarPadding(): Dp = 18.dp

    /**
     * 胶囊按钮占位宽度（小程序专用）
     * 小程序右侧导航栏有胶囊按钮，需要预留空间避免内容被遮挡
     */
    fun capsuleEndPadding(): Dp = if (isMiniApp()) 87.dp else 0.dp
}
