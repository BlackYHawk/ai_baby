plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "com.aibaby.demo"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.aibaby.demo"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(project(":core"))
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.tencent.kuikly-open:core-render-android:2.21.0-2.1.21")
}
