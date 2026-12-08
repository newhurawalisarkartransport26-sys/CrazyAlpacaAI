plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.crazyalpaca.ai"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.crazyalpaca.ai"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0-preview"
    }
}
