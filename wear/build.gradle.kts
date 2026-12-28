plugins {
    id("com.android.application")
}

android {
    namespace = "com.custom.analoginfoboard"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.custom.analoginfoboard"
        minSdk = 34
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}
