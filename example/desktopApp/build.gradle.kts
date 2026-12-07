plugins {
    org.jetbrains.kotlin.multiplatform
    alias(libs.plugins.composeJB)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    jvm("desktop")
    sourceSets {
        named("desktopMain") {
            dependencies {
                implementation(libs.compose.ui)
                implementation(libs.compose.foundation)
                implementation(libs.compose.material)
                implementation(projects.example.shared)
            }
        }
    }
}

compose.desktop {
    application {
        mainClass = "MainKt"
    }
}
