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

    androidResources {
        // Tạo danh sách ngôn ngữ từ các thư mục values-*, để Android 13+ cho chọn ngôn ngữ riêng cho app.
        generateLocaleConfig = true
    }

    bundle {
        language {
            // Người chơi có thể chọn ngôn ngữ khác ngôn ngữ của máy, nên gói cài đặt phải có đủ.
            enableSplit = false
        }
    }

    buildTypes {
        debug {
            // Thêm en-XA (chữ dài) và ar-XB (phải sang trái) để thử giao diện.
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
    implementation(project(":feature:home"))
    implementation(libs.activity.compose)
}
