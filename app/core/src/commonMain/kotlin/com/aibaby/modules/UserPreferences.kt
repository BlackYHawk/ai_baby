package com.aibaby.modules

import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.module.SharedPreferencesModule

/**
 * 用户偏好设置模块，用于保存和读取用户选择的模式
 * 使用 SharedPreferencesModule 进行持久化存储
 */
object UserPreferences {
    private const val KEY_USER_MODE = "user_mode"
    private const val KEY_IS_FIRST_LAUNCH = "is_first_launch"
    private const val KEY_IS_LOGGED_IN = "is_logged_in"

    /**
     * 用户模式枚举
     */
    enum class UserMode {
        PRECONCEPTION,  // 备孕调理
        PREGNANCY,      // 孕期跟踪
        BABY            // 宝宝成长
    }

    // 内存缓存
    private var cachedUserMode: UserMode? = null
    private var cachedIsFirstLaunch: Boolean? = null
    private var cachedIsLoggedIn: Boolean? = null

    /**
     * 保存用户选择的模式
     * @param pager Pager 用于获取 SharedPreferencesModule
     */
    fun saveUserMode(pager: Pager, mode: UserMode) {
        val sp = pager.acquireModule<SharedPreferencesModule>(SharedPreferencesModule.MODULE_NAME)
        sp.setString(KEY_USER_MODE, mode.name)
        sp.setString(KEY_IS_FIRST_LAUNCH, "false")
        // 更新缓存
        cachedUserMode = mode
        cachedIsFirstLaunch = false
    }

    /**
     * 获取用户选择的模式，如果未设置则返回null
     * @param pager Pager 用于获取 SharedPreferencesModule
     */
    fun getUserMode(pager: Pager): UserMode? {
        // 先检查缓存
        if (cachedUserMode != null) {
            return cachedUserMode
        }
        val sp = pager.acquireModule<SharedPreferencesModule>(SharedPreferencesModule.MODULE_NAME)
        val modeName = sp.getString(KEY_USER_MODE)
        return if (modeName.isNullOrEmpty()) {
            null
        } else {
            try {
                val mode = UserMode.valueOf(modeName)
                cachedUserMode = mode
                mode
            } catch (e: IllegalArgumentException) {
                null
            }
        }
    }

    /**
     * 检查是否是首次启动
     * @param pager Pager 用于获取 SharedPreferencesModule
     */
    fun isFirstLaunch(pager: Pager): Boolean {
        // 先检查缓存
        if (cachedIsFirstLaunch != null) {
            return cachedIsFirstLaunch!!
        }
        val sp = pager.acquireModule<SharedPreferencesModule>(SharedPreferencesModule.MODULE_NAME)
        val isFirst = sp.getString(KEY_IS_FIRST_LAUNCH)
        val result = isFirst.isNullOrEmpty() || isFirst == "true"
        cachedIsFirstLaunch = result
        return result
    }

    /**
     * 判断本地是否已登录
     * @param pager Pager 用于获取 SharedPreferencesModule
     */
    fun isLoggedIn(pager: Pager): Boolean {
        if (cachedIsLoggedIn != null) {
            return cachedIsLoggedIn!!
        }
        val sp = pager.acquireModule<SharedPreferencesModule>(SharedPreferencesModule.MODULE_NAME)
        val result = sp.getString(KEY_IS_LOGGED_IN) == "true"
        cachedIsLoggedIn = result
        return result
    }

    /**
     * 设置本地登录状态（登录成功时置为 true，登出时置为 false）
     * @param pager Pager 用于获取 SharedPreferencesModule
     */
    fun setLoggedIn(pager: Pager, value: Boolean) {
        val sp = pager.acquireModule<SharedPreferencesModule>(SharedPreferencesModule.MODULE_NAME)
        sp.setString(KEY_IS_LOGGED_IN, value.toString())
        cachedIsLoggedIn = value
    }

    /**
     * 清除用户偏好设置（用于登出等场景）
     * @param pager Pager 用于获取 SharedPreferencesModule
     */
    fun clear(pager: Pager) {
        val sp = pager.acquireModule<SharedPreferencesModule>(SharedPreferencesModule.MODULE_NAME)
        sp.setString(KEY_USER_MODE, "")
        sp.setString(KEY_IS_FIRST_LAUNCH, "true")
        sp.setString(KEY_IS_LOGGED_IN, "false")
        // 清除缓存
        cachedUserMode = null
        cachedIsFirstLaunch = null
        cachedIsLoggedIn = false
    }
}
