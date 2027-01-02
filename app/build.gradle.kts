plugins {
    id("ozu.android.application")
}

android {
    namespace = "ozu.puzzle"

    defaultConfig {
        applicationId = "ozu.puzzle"
        versionCode = 2
        versionName = "0.2.0"
    }

    // CI passes the signing key through environment variables. Without it, the release build is unsigned.
    val keystorePath = providers.environmentVariable("KEYSTORE_PATH").orNull
    if (keystorePath != null) {
        signingConfigs.create("release") {
            storeFile = file(keystorePath)
            storePassword = providers.environmentVariable("KEYSTORE_PASSWORD").get()
            keyAlias = providers.environmentVariable("KEY_ALIAS").get()
            keyPassword = providers.environmentVariable("KEY_PASSWORD").get()
        }
    }

    androidResources {
        // Builds the language list from the values-* folders, so Android 13+ can offer a per-app language.
        generateLocaleConfig = true
    }

    bundle {
        language {
            // Players may pick a language other than the device language, so the package must contain all of them.
            enableSplit = false
        }
    }

    buildTypes {
        debug {
            // Adds en-XA (long text) and ar-XB (right to left) for layout checks.
            isPseudoLocalesEnabled = true
        }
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
    implementation(project(":feature:game"))
    implementation(project(":feature:home"))
    implementation(libs.activity.compose)
}
