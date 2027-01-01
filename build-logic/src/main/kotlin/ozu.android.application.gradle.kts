plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jlleitschuh.gradle.ktlint")
}

android {
    configureAndroidCompose(this)
    defaultConfig {
        targetSdk = libs.int("targetSdk")
    }
}
