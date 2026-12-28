// Add this inside your mobile/build.gradle.kts and wear/build.gradle.kts android { defaultConfig { ... } } block:

val versionCodeProp = (project.findProperty("versionCode") as String?)?.toIntOrNull() ?: 1
val versionNameProp = (project.findProperty("versionName") as String?) ?: "1.0.$versionCodeProp"

android {
    defaultConfig {
        versionCode = versionCodeProp
        versionName = versionNameProp
    }
}
