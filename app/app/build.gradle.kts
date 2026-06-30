plugins {
    kotlin("multiplatform") version "2.1.21"
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose") // Kotlin 2.0+ 内置 Compose 插件
    id("com.google.devtools.ksp")
}

// Kuikly 编译插件没有发布 Gradle plugin marker,通过 buildscript classpath 引入
apply(plugin = "com.tencent.kuikly-open.kuikly")

kotlin {
    androidTarget()
    iosX64()
    iosArm64()
    iosSimulatorArm64()
    js {
        browser()
        binaries.library()
    }
    applyDefaultHierarchyTemplate()

    sourceSets {
        val commonMain by getting {
            dependencies {
                // Kuikly Compose 三件套(commonMain)
                implementation("com.tencent.kuikly-open:compose:2.21.0-2.1.21")
                implementation("com.tencent.kuikly-open:core:2.21.0-2.1.21")
                implementation("com.tencent.kuikly-open:core-annotations:2.21.0-2.1.21")

                // 替代旧 library-sqlite
                implementation("app.cash.sqldelight:coroutines-extensions:2.0.0")
                implementation("app.cash.sqldelight:runtime:2.0.0")

            }
        }
        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.1")
            }
        }
        val androidMain by getting {
            dependencies {
                // Android 平台渲染层
                implementation("com.tencent.kuikly-open:core-render-android:2.21.0-2.1.21")

                // JPush / Bugly 暂时 stub 掉:这些 SDK 不在任何公共 Maven 仓库
                // (Central / jitpack / Aliyun / Huawei / Tencent mirror)。
                // 真实集成推迟到 Task 32。原生层留空即可,模块代码占位见 commonMain。
            }
        }
        val iosMain by getting {
            dependencies {
                // iOS 通过 CocoaPods/SPM 引入,build.gradle 中无需 Maven 坐标
            }
        }
        val jsMain by getting {
            dependencies {
                // 微信小程序渲染层
                implementation("com.tencent.kuikly-open:core-wx:2.21.0-2.1.21")
            }
        }
    }
}

android {
    namespace = "com.aibaby"
    compileSdk = 34
}

ksp {
    arg("moduleId", "app")
    arg("isMainModule", "true")
    arg("enableMultiModule", "false")
}

// 配置 Kuikly 小程序 JS 编译
afterEvaluate {
    @Suppress("UNCHECKED_CAST")
    val config = extensions.findByName("kuikly") as? com.tencent.kuikly.gradle.config.KuiklyConfig
    config?.js {
        outputName("ai_baby")
        buildParallel(true)
    }
}

