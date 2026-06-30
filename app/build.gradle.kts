plugins {
    id("com.android.application") version "8.2.0" apply false
    id("com.android.library") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "2.1.21" apply false
    id("org.jetbrains.kotlin.multiplatform") version "2.1.21" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.1.21" apply false
    id("com.google.devtools.ksp") version "2.1.21-2.0.1" apply false
}

// Kuikly 编译插件没有发布 Gradle plugin marker,直接走 classpath
buildscript {
    repositories {
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
    }
    dependencies {
        classpath("com.tencent.kuikly-open:core-gradle-plugin:2.21.0-2.1.21")
    }
}
