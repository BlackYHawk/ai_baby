// 鸿蒙产物专用构建脚本（配合 ../settings.ohos.gradle.kts 使用）。
// Kuikly 定制 Kotlin 工具链 2.0.21-KBA-010 支持 ohosArm64 目标，
// 与主工程 Kotlin 2.1.21 无法共存于同一次构建，因此单独成文件。
//
// 编译 so 产物:
//   OHOS_SDK_HOME=<ohos sdk> ./gradlew -c settings.ohos.gradle.kts :core:linkDebugSharedOhosArm64
plugins {
    kotlin("multiplatform") version "2.0.21-KBA-010"
    kotlin("plugin.compose") version "2.0.21-KBA-010"
    id("com.google.devtools.ksp") version "2.0.21-1.0.27"
}

kotlin {
    ohosArm64 {
        binaries.sharedLib("shared") {
            freeCompilerArgs += "-Xadd-light-debug=enable"
            linkerOpts += "--build-id=sha1"
        }
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                // 鸿蒙版 Kuikly SDK（-ohos 后缀, 版本需与其它端 2.21.0 对齐）
                implementation("com.tencent.kuikly-open:core:2.21.0-2.0.21-ohos")
                implementation("com.tencent.kuikly-open:core-annotations:2.21.0-2.0.21-ohos")
                implementation("com.tencent.kuikly-open:compose:2.21.0-2.0.21-ohos")
            }
        }
    }

    compilerOptions {
        freeCompilerArgs.addAll(
            "-opt-in=kotlin.ExperimentalStdlibApi",
            "-opt-in=kotlinx.cinterop.ExperimentalForeignApi",
            "-opt-in=kotlin.experimental.ExperimentalNativeApi",
            "-P", "plugin:androidx.compose.compiler.plugins.kotlin:suppressKotlinVersionCompatibilityCheck=true"
        )
    }
}

dependencies {
    add("kspOhosArm64", "com.tencent.kuikly-open:core-ksp:2.21.0-2.0.21-ohos")
}

ksp {
    arg("moduleId", "app")
    arg("isMainModule", "true")
    arg("enableMultiModule", "false")
    arg("catchException", "false")
}
