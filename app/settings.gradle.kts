pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "kuikly"
include(":core")
include(":render-web:base")
include(":render-web:miniapp")
include(":androidApp")
include(":miniApp")
