plugins {
    id("ozu.android.application")
}

android {
    namespace = "ozu.puzzle"

    defaultConfig {
        applicationId = "ozu.puzzle"
        versionCode = 1
        versionName = "0.1.0"
    }

    // CI truyền khóa ký qua biến môi trường; không có thì bản release không được ký.
    val keystorePath = providers.environmentVariable("KEYSTORE_PATH").orNull
    if (keystorePath != null) {
        signingConfigs.create("release") {
            storeFile = file(keystorePath)
            storePassword = providers.environmentVariable("KEYSTORE_PASSWORD").get()
            keyAlias = providers.environmentVariable("KEY_ALIAS").get()
            keyPassword = providers.environmentVariable("KEY_PASSWORD").get()
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.findByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    implementation(project(":core:designsystem"))
    implementation(project(":feature:home"))
    implementation(libs.activity.compose)
}
