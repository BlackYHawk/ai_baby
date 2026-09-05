// 鸿蒙产物专用 settings（Kuikly 定制 Kotlin 工具链与主工程 2.1.21 无法混用）。
// 用法: OHOS_SDK_HOME=<ohos sdk> ./gradlew -c settings.ohos.gradle.kts :core:linkDebugSharedOhosArm64
import org.gradle.api.initialization.resolve.RepositoriesMode

pluginManagement {
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
        maven("https://mirrors.tencent.com/nexus/repository/gradle-plugins/")
    }
    plugins {
        id("org.jetbrains.kotlin.multiplatform") version "2.0.21-KBA-010"
        id("org.jetbrains.kotlin.plugin.compose") version "2.0.21-KBA-010"
        id("com.google.devtools.ksp") version "2.0.21-1.0.27"
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
    }
}

// 鸿蒙编译链下各模块改用 build.ohos.gradle.kts
val buildFileName = "build.ohos.gradle.kts"
rootProject.buildFileName = buildFileName
rootProject.name = "kuikly-ohos"
include(":core")
project(":core").buildFileName = buildFileName
