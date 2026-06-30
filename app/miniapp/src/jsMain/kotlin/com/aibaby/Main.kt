package com.aibaby

/**
 * 微信小程序 JS 入口。
 *
 * Kuikly KSP 处理器已在 :app 模块生成 [callKotlinMethod] 导出函数,
 * 小程序壳工程通过该函数与 Kotlin/JS 侧通信。
 *
 * 本文件作为 miniapp 模块的编译入口,
 * 实际的桥接逻辑由 KSP 生成的 KuiklyCoreEntry.kt 完成。
 */
fun main() {
    // KSP 生成的 callKotlinMethod 已通过 @JsExport 导出,
    // 小程序壳工程直接调用即可,无需额外初始化。
}
