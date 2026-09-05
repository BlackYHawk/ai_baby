import org.gradle.api.initialization.resolve.RepositoriesMode

pluginManagement {
    repositories {
        google()
        maven("https://maven.aliyun.com/repository/public")
        gradlePluginPortal()
        mavenCentral()
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
    }
    plugins {
        id("com.android.library") version "8.2.0"
        id("org.jetbrains.kotlin.android") version "2.1.21"
        id("org.jetbrains.kotlin.multiplatform") version "2.1.21"
        id("org.jetbrains.kotlin.plugin.compose") version "2.1.21"
        id("org.jetbrains.kotlin.native.cocoapods") version "2.1.21"
        id("com.google.devtools.ksp") version "2.1.21-2.0.1"
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        maven("https://maven.aliyun.com/repository/public")
        maven("https://maven.aliyun.com/repository/jcenter")
        maven("https://maven.aliyun.com/repository/google")
        mavenCentral()
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
        maven("https://jitpack.io") // JPush / Bugly 走原生,备用
    }
}

// 注: core 模块的实际构建统一走上层 gradle 根(app/settings.gradle.kts),
// 此文件仅为 IDE 单独打开本目录时提供配置。
rootProject.name = "kuikly-core"
