import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.kotlinCocoapods)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.kotlinxSerialization)
    alias(libs.plugins.sqlDelight)
    id("com.github.gmazzo.buildconfig") version "5.3.5"

}

val localProperties = Properties().apply {
    val localPropertiesFile = rootProject.file("local.properties")
    if (localPropertiesFile.exists()) {
        load(FileInputStream(localPropertiesFile))
    } else {
        println("Warning: local.properties file not found. API keys might be missing.")
    }
}

buildConfig {
    packageName("com.example.tmdbunlamkmm")

    buildConfigField("String", "API_KEY", "\"${localProperties.getProperty("TMDB_API_KEY") ?: ""}\"")
    buildConfigField("String", "BASE_URL", "\"${localProperties.getProperty("BASE_URL") ?: ""}\"")
    buildConfigField("Boolean", "IS_DEBUG", "${project.findProperty("DEBUG") ?: "false"}")
}

kotlin {
    androidTarget {
        compilations.all {
            compileTaskProvider.configure {
                compilerOptions {
                    jvmTarget.set(JvmTarget.JVM_1_8)
                }
            }
        }
    }
    iosX64()
    iosArm64()
    iosSimulatorArm64()


    sqldelight {
        databases {
            create("MovieDatabase") {
                packageName.set("com.example.tmdbunlamkmm")   // el paquete donde se va a generar
            }
        }
    }

    cocoapods {
        summary = "Some description for the Shared Module"
        homepage = "Link to the Shared Module homepage"
        version = "1.0"
        ios.deploymentTarget = "16.0"
        podfile = project.file("../iosApp/Podfile")
        framework {
            baseName = "shared"
            isStatic = true
        }
    }

    sourceSets {
        androidMain.dependencies {
            //KTOR ANDROID
            implementation(libs.ktor.client.okhttp)

            //FIREBASE
            // implementation(project.dependencies.platform(libs.firebase.bom))

            //SQLDELIGHT
            implementation(libs.sqldelight.android)
        }

        commonMain.dependencies {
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

            //FIREBASE
//            implementation(libs.gitlive.firebase.auth) //  AUTH
//            implementation(libs.gitlive.firebase.firestore) //  FIRESTORE

            //COROUTINES
            implementation(libs.kotlinx.coroutines.core)

            //SQLDELIGHT
            implementation(libs.sqldelight.coroutines)

            //NAVIGATION
            implementation(libs.navigation.compose)

        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }

        iosMain.dependencies {
            //KTOR
            implementation(libs.ktor.client.darwin)

            //SQLDELIGHT
            implementation(libs.sqldelight.native)
        }

    }
}

android {
    namespace = "com.example.tmdbunlamkmm"
    compileSdk = 35
    defaultConfig {
        minSdk = 32
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

