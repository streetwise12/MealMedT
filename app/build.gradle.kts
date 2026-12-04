plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val timerMinutes = providers.gradleProperty("timerMinutes").orElse("30").get()

android {
    namespace = "com.example.medreminder"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.medreminder"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        buildConfigField("int", "TIMER_MINUTES", timerMinutes)
    }

    buildFeatures {
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
