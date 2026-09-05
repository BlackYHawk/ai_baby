package com.aibaby.utils

actual fun currentTimeMillis(): Long = kotlin.js.Date.now().toLong()
