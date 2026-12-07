import io.github.alexzhirkevich.cupertino.build.cupertinoCompileSdk
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    com.android.application
    alias(libs.plugins.composeJB)
    alias(libs.plugins.composeCompiler)
}

val _jvmTarget = findProperty("jvmTarget") as String

android {
    namespace = "com.myapplication"
    compileSdk { version = cupertinoCompileSdk() }

    defaultConfig {
        minSdk = (findProperty("android.minSdk") as String).toInt()
        targetSdk = (findProperty("android.targetSdk") as String).toInt()

        applicationId = "com.myapplication.MyApplication"
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.toVersion(_jvmTarget)
        targetCompatibility = JavaVersion.toVersion(_jvmTarget)
    }
}

dependencies {
    implementation(projects.example.shared)

    implementation(libs.androidx.appcompat)
    implementation(libs.activity.compose)
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.fromTarget(_jvmTarget)
    }
}
