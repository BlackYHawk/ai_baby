// Kuikly 微信小程序渲染运行时（源码 vendored 自 KuiklyUI 2.21.0 的 core-render-web/miniapp）。
plugins {
    kotlin("multiplatform")
}

kotlin {
    js(IR) {
        moduleName = "KuiklyCore-render-web-miniapp"
        browser {
            webpackTask {
                outputFileName = "${moduleName}.js"
                // 禁用 webpack 的代码压缩和混淆
                mode = org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpackConfig.Mode.DEVELOPMENT
            }
            commonWebpackConfig {
                output?.library = null
                devtool = null
            }
        }
        binaries.executable()

        // 禁用成员名称混淆（小程序反射式调用依赖稳定的成员名）
        compilations.all {
            compileTaskProvider.configure {
                compilerOptions {
                    freeCompilerArgs.addAll(
                        "-Xir-minimized-member-names=false",
                        "-Xir-property-lazy-initialization=false"
                    )
                }
            }
        }
    }

    sourceSets {
        val jsMain by getting {
            dependencies {
                api(project(":render-web:base"))
            }
        }
    }
}
