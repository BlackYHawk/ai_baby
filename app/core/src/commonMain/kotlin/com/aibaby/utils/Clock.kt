package com.aibaby.utils

/**
 * 跨平台当前时间戳（毫秒）。
 * Android 走 System.currentTimeMillis；iOS/鸿蒙走 POSIX clock_gettime。
 */
expect fun currentTimeMillis(): Long
