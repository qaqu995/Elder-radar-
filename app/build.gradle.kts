
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "pl.eldermt2.radar"
    compileSdk = 35

    defaultConfig {
        applicationId = "pl.eldermt2.radar"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
