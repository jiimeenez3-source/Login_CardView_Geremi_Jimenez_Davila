plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.pena_madridista"
    compileSdk {
        version = release(37)
    }
    buildFeatures {
        viewBinding = true
    }
    defaultConfig {
        applicationId = "com.example.pena_madridista"
        // API 21 para poder probar la llamada en un emulador con API inferior a la 23
        minSdk = 21
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.cardview)
}
