plugins {
    id("com.android.application")
}

val versionCodeProp = (project.findProperty("versionCode") as String?)?.toIntOrNull() ?: 1
val versionNameProp = (project.findProperty("versionName") as String?) ?: "1.0.$versionCodeProp"

android {
    namespace = "com.custom.analoginfoboard"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.custom.analoginfoboard"
        minSdk = 34
        targetSdk = 34
        versionCode = versionCodeProp
        versionName = versionNameProp
    }

    buildTypes {
        // Watch Face Format APKs must be code-free: R8 strips the generated classes.dex
        debug {
            isMinifyEnabled = true
            isShrinkResources = false
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = false
        }
    }
}
