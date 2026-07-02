import de.undercouch.gradle.tasks.download.Download
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.net.URL
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.android.ksp)

    alias(libs.plugins.download)
    alias(libs.plugins.room)
    alias(libs.plugins.serialization)
}

val server = "https://naturblick.museumfuernaturkunde.berlin"

tasks.register("downloadDB", type = Download::class) {
    src("$server/app-content/leicht-db")
    dest(layout.buildDirectory.file("assets/django-leicht-db.sqlite3"))
    readTimeout(60000)
    overwrite(false)
}

tasks.register("downloadImages") {
    doLast {
        val csvUrl = "$server/app-content/leicht-image-list/"
        val csvContent =
            URL(csvUrl).readText().lines().map { it.split(",") }.filter { it.size == 3 }
        csvContent.forEach { line ->
            val prefix = line[0]
            val imageUrl = line[1]
            val speciesId = line[2].toInt()
            if (prefix != "audio") {
                val destFile =
                    layout.buildDirectory.file("generated/downloaded-res/drawable-nodpi/${prefix}_$speciesId.jpg".lowercase())
                download.run {
                    src("$server$imageUrl")
                    dest(destFile)
                    overwrite(false)
                }
            } else {
                val destFile =
                    layout.buildDirectory.file("generated/downloaded-res/raw/${prefix}_$speciesId.mp3".lowercase())
                download.run {
                    src("$server$imageUrl")
                    dest(destFile)
                    overwrite(false)
                }
            }
        }
    }
}


android {
    namespace = "berlin.mfn.naturblick.leicht"
    compileSdk = 36

    defaultConfig {
        applicationId = "berlin.mfn.naturblick.leicht"
        minSdk = 25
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
    kotlin {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_17
        }
    }
    buildFeatures {
        compose = true
    }
    sourceSets.named("main") {
        res {
            srcDir(layout.buildDirectory.dir("generated/downloaded-res"))
        }
        assets {
            srcDir(layout.buildDirectory.dir("assets"))
        }
    }
    tasks.named("preBuild") {
        dependsOn(tasks.named("downloadDB"))
        dependsOn(tasks.named("downloadImages"))
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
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

    ksp(libs.room.compiler)
}