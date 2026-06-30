package com.aibaby.demo

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Size
import android.view.WindowManager
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.aibaby.App
import com.tencent.kuikly.core.render.android.IKuiklyRenderExport
import com.tencent.kuikly.core.render.android.IKuiklyRenderViewLifecycleCallback
import com.tencent.kuikly.core.render.android.context.KuiklyRenderCoreExecuteModeBase
import com.tencent.kuikly.core.render.android.exception.ErrorReason
import com.tencent.kuikly.core.render.android.expand.KuiklyRenderViewBaseDelegator
import com.tencent.kuikly.core.render.android.expand.KuiklyRenderViewBaseDelegatorDelegate
import com.tencent.kuikly.core.render.android.performace.KRMonitorType
import com.tencent.kuikly.core.render.android.performace.KRPerformanceData
import com.tencent.kuikly.core.render.android.performace.launch.KRLaunchData
class MainActivity : AppCompatActivity() {

    private var delegator: KuiklyRenderViewBaseDelegator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("AIBaby", "onCreate start")

        // 启用全屏模式，延伸到状态栏和导航栏区域
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // 设置状态栏和导航栏透明
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.TRANSPARENT

        // 设置导航栏使用浅色图标（深色背景时）
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightNavigationBars = false
            isAppearanceLightStatusBars = false
        }

        App.bootstrap(this)

        val container = FrameLayout(this).apply {
            // 设置容器可以延伸到系统窗口区域
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
            fitsSystemWindows = false
        }
        setContentView(container)

        val delegate = object : KuiklyRenderViewBaseDelegatorDelegate {
            override fun registerExternalRenderView(export: IKuiklyRenderExport) {}
            override fun registerExternalModule(export: IKuiklyRenderExport) {}
            override fun registerTDFModule(export: IKuiklyRenderExport) {}
            override fun registerViewExternalPropHandler(export: IKuiklyRenderExport) {}
            override fun coreExecuteModeX() = KuiklyRenderCoreExecuteModeBase.JVM
            override fun performanceMonitorTypes(): List<KRMonitorType> = emptyList()
            override fun onKuiklyRenderViewCreated() { Log.d("AIBaby", ">>> onKuiklyRenderViewCreated") }
            override fun onKuiklyRenderContentViewCreated() {}
            override fun syncRenderingWhenPageAppear() = false
            override fun enablePreloadClass() = false
            override fun softInputMode(): Int? = null
            override fun onGetLaunchData(data: KRLaunchData) {}
            override fun onGetPerformanceData(data: KRPerformanceData) {}
            override fun onUnhandledException(t: Throwable, reason: ErrorReason, mode: KuiklyRenderCoreExecuteModeBase) {
                Log.e("AIBaby", ">>> UnhandledException: $reason", t)
            }
            override fun onPageLoadComplete(success: Boolean, reason: ErrorReason?, mode: KuiklyRenderCoreExecuteModeBase) {
                Log.d("AIBaby", ">>> onPageLoadComplete: success=$success, reason=$reason")
            }
            override fun syncSendEvent(event: String) = false
            override fun useHostDisplayMetrics() = true
            override fun enableContextReplace() = false
            override fun debugLogEnable() = true
        }

        val d = KuiklyRenderViewBaseDelegator(delegate)

        d.addKuiklyRenderViewLifeCycleCallback(object : IKuiklyRenderViewLifecycleCallback {
            override fun onInit() { Log.d("AIBaby", ">>> onInit") }
            override fun onPreloadClassFinish() { Log.d("AIBaby", ">>> onPreloadClassFinish") }
            override fun onInitCoreStart() { Log.d("AIBaby", ">>> onInitCoreStart") }
            override fun onInitCoreFinish() { Log.d("AIBaby", ">>> onInitCoreFinish") }
            override fun onInitContextStart() { Log.d("AIBaby", ">>> onInitContextStart") }
            override fun onInitContextFinish() { Log.d("AIBaby", ">>> onInitContextFinish") }
            override fun onCreateInstanceStart() { Log.d("AIBaby", ">>> onCreateInstanceStart") }
            override fun onCreateInstanceFinish() { Log.d("AIBaby", ">>> onCreateInstanceFinish") }
            override fun onFirstFramePaint() { Log.d("AIBaby", ">>> onFirstFramePaint!") }
            override fun onResume() {}
            override fun onPause() {}
            override fun onDestroy() {}
            override fun onRenderException(t: Throwable, reason: ErrorReason) {
                Log.e("AIBaby", ">>> RenderException: $reason", t)
            }
        })

        val dm = resources.displayMetrics
        val windowManager = getSystemService(WINDOW_SERVICE) as android.view.WindowManager
        val point = android.graphics.Point()
        windowManager.defaultDisplay.getRealSize(point)
        val screenSize = Size(point.x, point.y)

        // onAttach(container, contextCode, pageName, pageData, size, assetsPath)
        d.onAttach(container, "", "HomePage", emptyMap(), screenSize, "")
        Log.d("AIBaby", "onAttach called")

        delegator = d
    }

    override fun onResume() {
        super.onResume()
        delegator?.onResume()
    }

    override fun onPause() {
        super.onPause()
        delegator?.onPause()
    }

    override fun onDestroy() {
        delegator?.onDetach()
        delegator = null
        super.onDestroy()
    }
}
