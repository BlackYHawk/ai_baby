plugins {
    kotlin("multiplatform") version "2.1.21"
}

kotlin {
    js {
        browser()
        binaries.executable()
    }

    sourceSets {
        val jsMain by getting {
            dependencies {
                implementation(project(":app"))
                implementation("com.tencent.kuikly-open:core-wx:2.21.0-2.1.21")
            }
        }
    }
}

// 将 :app 模块的 JS 产物同步到小程序壳工程
tasks.register<Copy>("syncJsToMiniapp") {
    description = "将 Kotlin/JS 编译产物复制到 miniapp/dist/kotlin"
    group = "kuikly"
    from(project(":app").layout.buildDirectory.dir("compileSync/js/main/developmentLibrary/kotlin"))
    include("*.js")
    into(layout.projectDirectory.dir("dist/kotlin"))
}
