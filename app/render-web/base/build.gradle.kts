// Kuikly Web 渲染层公共 base 模块（源码 vendored 自 KuiklyUI 2.21.0 的 core-render-web/base，
// 该产物未发布到 maven，官方同样以源码工程方式依赖）。
plugins {
    kotlin("multiplatform")
}

kotlin {
    js(IR) {
        moduleName = "KuiklyCore-render-web-base"
        browser {
            webpackTask {
                outputFileName = "${moduleName}.js"
            }
            commonWebpackConfig {
                output?.library = null // 只导出必要入口函数
            }
        }
        binaries.executable()
        generateTypeScriptDefinitions()
    }

    sourceSets {
        val jsMain by getting {
            dependencies {
                implementation(kotlin("stdlib-js"))
            }
        }
    }
}
