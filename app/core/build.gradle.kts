import com.tencent.kuikly.gradle.config.KuiklyConfig

plugins {
    kotlin("multiplatform")
    kotlin("native.cocoapods")
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose") // Kotlin 2.0+ 内置 Compose 插件
    id("com.google.devtools.ksp")
}

// 本模块作为独立 gradle 根使用时(iOS podspec 的 syncFramework 脚本阶段以 -p 本目录执行),
// Kuikly 编译插件没有发布 Gradle plugin marker,需要在这里提供 buildscript classpath。
buildscript {
    repositories {
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
    }
    dependencies {
        classpath("com.tencent.kuikly-open:core-gradle-plugin:2.21.0-2.1.21")
    }
}

// Kuikly 编译插件没有发布 Gradle plugin marker,通过 buildscript classpath 引入
apply(plugin = "com.tencent.kuikly-open.kuikly")

kotlin {
    androidTarget()
    iosX64()
    iosArm64()
    iosSimulatorArm64()
    js(IR) {
        moduleName = "ai_baby"
        browser {
            webpackTask {
                outputFileName = "ai_baby.js"
            }
            commonWebpackConfig {
                output?.library = null // 不导出全局对象,只导出必要入口函数
                devtool = "source-map"
            }
        }
        binaries.executable()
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

    // iOS 宿主通过 CocoaPods 集成业务 framework(静态库, 名字 shared.framework)
    cocoapods {
        summary = "AI Baby Kuikly business framework"
        homepage = "https://github.com/Tencent-TDS/KuiklyUI"
        version = "1.0"
        ios.deploymentTarget = "14.1"
        framework {
            isStatic = true
            baseName = "shared"
        }
        // 默认脚本以 -p 本模块目录执行,但本模块不是独立可构建的 gradle 根
        // (settings 里的 :core 指向不存在的子目录),因此改为以主 gradle 工程根执行。
        extraSpecAttributes["script_phases"] = """
            [
                {
                    :name => 'Build app',
                    :execution_position => :before_compile,
                    :shell_path => '/bin/sh',
                    :script => <<-SCRIPT
                        if [ "YES" = "${'$'}OVERRIDE_KOTLIN_BUILD_IDE_SUPPORTED" ]; then
                          echo "Skipping Gradle build task invocation due to OVERRIDE_KOTLIN_BUILD_IDE_SUPPORTED environment variable set to \\"YES\\""
                          exit 0
                        fi
                        set -ev
                        REPO_ROOT="${'$'}PODS_TARGET_SRCROOT"
                        "${'$'}REPO_ROOT/../gradlew" -p "${'$'}REPO_ROOT/.." :core:syncFramework \
                            -Pkotlin.native.cocoapods.platform=${'$'}PLATFORM_NAME \
                            -Pkotlin.native.cocoapods.archs="${'$'}ARCHS" \
                            -Pkotlin.native.cocoapods.configuration="${'$'}CONFIGURATION"
                    SCRIPT
                }
            ]
        """.trimIndent()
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

// 配置 Kuikly 小程序 JS 编译。
// 必须在配置阶段直接配置；若放到 afterEvaluate，
// 插件自身的 afterEvaluate 会先执行并因 js config 为空而跳过 packLocalJsBundle 任务注册。
// 插件经 buildscript classpath 引入、无 DSL 访问器，用 extensions.configure 获取扩展。
extensions.configure<KuiklyConfig>("kuikly") {
    js {
        outputName("ai_baby")
        buildParallel(true)
    }
}

