import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlinxSerialization)

}

android {

    val localProperties = Properties().apply {
        val localPropertiesFile = rootProject.file("local.properties")
        if (localPropertiesFile.exists()) {
            load(FileInputStream(localPropertiesFile))
        } else {
            println("Warning: local.properties file not found. API keys might be missing.")
        }
    }

    namespace = "com.example.tmdbunlamkmm.android"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.tmdbunlamkmm.android"
        minSdk = 32
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false

        }
        getByName("debug") {
            buildConfigField("String", "API_KEY", "\"${localProperties.getProperty("TMDB_API_KEY") ?: "Unknown Key"}\"")
            buildConfigField("String", "BASE_URL", "\"${localProperties.getProperty("BASE_URL") ?: "Unknown Base Url"}\"")
        }

    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    implementation(projects.shared)
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.material3)
    implementation(libs.androidx.activity.compose)
    debugImplementation(libs.compose.ui.tooling)

    //KTOR
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.client.logging)

    //DEPENDENCY INJECTION KOIN
    implementation(libs.koin.core)
    implementation(libs.koin.compose)
    implementation(libs.koin.compose.viewmodel)

    //NAPIER LOGS
    implementation(libs.napier)


    //COROUTINES
    implementation(libs.kotlinx.coroutines.core)

    //SHIMMER
    implementation(libs.compose.shimmer)

    //IMAGES
    implementation(libs.coil.compose)
    implementation(libs.coil.network.ktor)
    implementation(libs.coil.compose.core)
    implementation(libs.coil.mp)

    //VIDEOPLAYER
    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.media3.exoplayer.dash)
    implementation(libs.androidx.media3.ui)
    implementation(libs.androidx.media3.ui.compose)

    implementation(libs.koin.core)
    implementation(libs.koin.android)



}