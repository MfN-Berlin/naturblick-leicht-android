import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.android.ksp)
    alias(libs.plugins.room)
    alias(libs.plugins.serialization)
}

val server = "https://naturblick.museumfuernaturkunde.berlin"

android {
    namespace = "berlin.mfn.naturblick.leicht"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "berlin.mfn.naturblick.leicht"
        minSdk = 26
        targetSdk = 36
        val versionProperties = Properties().apply {
            file("../version.properties").inputStream().use { fis ->
                load(fis)
            }
        }
        versionCode = versionProperties.getProperty("version.code").toInt()
        versionName = versionProperties.getProperty("version.name")

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    signingConfigs {
        create("release") {
            keyAlias = "naturblick-leicht"
            keyPassword = System.getenv("KEY_PASSWORD")
            storeFile = file("../upload-keystore.jks")
            storePassword = System.getenv("KEYSTORE_PASSWORD")
        }
    }
    room {
        schemaDirectory("$projectDir/schemas")
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
        debug {
            applicationIdSuffix = ".debug"
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
    }
}
dependencies {
    implementation(libs.androidx.compose.material3.window.size.class1)
    implementation(libs.androidx.compose.runtime)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.compose.material.icons.core)
    debugImplementation(libs.androidx.ui.tooling)
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    implementation(libs.androidx.lifecycle.compose)
    implementation(libs.androidx.datastore)
    implementation(libs.androidx.navigation)
    implementation(libs.kotlinx.datetime)
    implementation(libs.allegro.tradukisto)


    ksp(libs.room.compiler)
}