import java.nio.file.Paths

plugins {
    kotlin("multiplatform")
}

kotlin {
    js(IR) {
        browser {
            webpackTask {
                outputFileName = "miniprogramApp.js"
            }
            commonWebpackConfig {
                output?.library = null // 不导出全局对象,只导出必要入口函数
                devtool = null
            }
        }
        // 渲染代码与宿主代码打包成一份可直接运行的 js
        binaries.executable()
    }
    sourceSets {
        val jsMain by getting {
            dependencies {
                // 微信小程序渲染运行时(源码模块, vendored 自 KuiklyUI 2.21.0 core-render-web)
                implementation(project(":render-web:base"))
                implementation(project(":render-web:miniapp"))
            }
        }
    }
}

// 业务工程(:core)与业务 bundle 名（kuikly js outputName）
val businessPathName = "core"
val businessBundleName = "ai_baby"

/**
 * 将 :core 编译产出的业务 JS bundle 拷贝到 dist/business
 */
// 业务 bundle 由 packLocalJSBundle* 产出到 core/build/dist/js/{buildSubPath}/
fun copyLocalJSBundle(buildSubPath: String) {
    val destDir = Paths.get(project.buildDir.absolutePath, "../", "dist", "business").toFile()
    if (!destDir.exists()) {
        destDir.mkdirs()
    } else {
        destDir.deleteRecursively()
    }

    val sourceDir = Paths.get(
        project.rootDir.absolutePath, businessPathName, "build", "dist", "js", buildSubPath
    ).toFile()
    project.copy {
        from(sourceDir) {
            include("${businessBundleName}.js")
        }
        into(destDir)
    }
}

project.afterEvaluate {
    // 生成 webpack 配置(小程序环境不支持 eval,统一 target=node)
    tasks.register("generateWebpackConfig") {
        group = "kuikly"
        description = "Generate webpack configuration before compilation"
        doLast {
            val configDir = File(projectDir.absolutePath, "webpack.config.d")
            if (!configDir.exists()) {
                configDir.mkdirs()
            }
            val configFile = File(configDir, "config.js")
            configFile.writeText("config.target = 'node';")
        }
    }

    tasks.named("compileKotlinJs") { dependsOn("generateWebpackConfig") }
    tasks.named("jsBrowserDevelopmentWebpack") { dependsOn("generateWebpackConfig") }
    tasks.named("jsBrowserProductionWebpack") { dependsOn("generateWebpackConfig") }

    // 渲染宿主 webpack 产物同步到 dist/lib
    tasks.register<Copy>("syncRenderProductionToDist") {
        from("$buildDir/kotlin-webpack/js/productionExecutable")
        into("$projectDir/dist/lib")
        include("**/*.js", "**/*.d.ts")
    }

    tasks.register<Copy>("syncRenderDevelopmentToDist") {
        from("$buildDir/kotlin-webpack/js/developmentExecutable")
        into("$projectDir/dist/lib")
        include("**/*.js", "**/*.d.ts")
    }

    tasks.register<Copy>("copyAssets") {
        val assetsDir = Paths.get(project.rootDir.absolutePath, businessPathName, "src/commonMain/assets").toFile()
        from(assetsDir)
        into("$projectDir/dist/assets")
        include("**/**")
    }

    tasks.named("jsBrowserProductionWebpack") { finalizedBy("syncRenderProductionToDist") }
    tasks.named("jsBrowserDevelopmentWebpack") { finalizedBy("syncRenderDevelopmentToDist") }

    tasks.register("jsMiniAppProductionWebpack") {
        group = "kuikly"
        dependsOn("jsBrowserProductionWebpack")
        copyLocalJSBundle("productionExecutable")
    }

    tasks.register("jsMiniAppDevelopmentWebpack") {
        group = "kuikly"
        dependsOn("jsBrowserDevelopmentWebpack")
        copyLocalJSBundle("developmentExecutable")
    }
}
