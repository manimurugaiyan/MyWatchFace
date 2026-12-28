// Standard mobile/build.gradle.kts plugins block for Kotlin 2.0 + Compose:
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

// Add inside android { defaultConfig { ... } }:
val versionCodeProp = (project.findProperty("versionCode") as String?)?.toIntOrNull() ?: 1
val versionNameProp = (project.findProperty("versionName") as String?) ?: "1.0.$versionCodeProp"

android {
    defaultConfig {
        versionCode = versionCodeProp
        versionName = versionNameProp
    }
}
