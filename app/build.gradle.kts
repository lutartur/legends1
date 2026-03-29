import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
}

// Load signing credentials:
//   • locally  — from keystore.properties (git-ignored)
//   • CI/CD    — from environment variables (override keystore.properties values)
val keystoreProps = Properties().also { props ->
    val f = rootProject.file("keystore.properties")
    if (f.exists()) props.load(f.inputStream())
}

fun keystoreProp(envKey: String, propKey: String): String =
    System.getenv(envKey) ?: keystoreProps.getProperty(propKey, "")

android {
    namespace  = "com.legends.game"
    compileSdk = 35

    defaultConfig {
        applicationId  = "com.legends.game"
        minSdk         = 30
        targetSdk      = 35
        versionCode    = 1
        versionName    = "1.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // Only package the locales we actually ship
        resourceConfigurations += listOf("en", "ru", "de", "fr", "es", "it")
    }

    val storeFilePath = keystoreProp("KEYSTORE_FILE", "storeFile")
    val hasSigningConfig = storeFilePath.isNotBlank() && rootProject.file(storeFilePath).exists()

    signingConfigs {
        if (hasSigningConfig) {
            create("release") {
                storeFile     = rootProject.file(storeFilePath)
                storePassword = keystoreProp("KEYSTORE_PASSWORD", "storePassword")
                keyAlias      = keystoreProp("KEY_ALIAS",         "keyAlias")
                keyPassword   = keystoreProp("KEY_PASSWORD",      "keyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled    = true
            isShrinkResources  = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (hasSigningConfig) signingConfig = signingConfigs.getByName("release")
        }
        debug {
            applicationIdSuffix = ".debug"
            isDebuggable        = true
            versionNameSuffix   = "-debug"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose     = true
        buildConfig = true
    }

    // Publish as Android App Bundle for Play Store
    bundle {
        language { enableSplit = true }
        density  { enableSplit = true }
        abi      { enableSplit = true }
    }
}

dependencies {
    // Core
    implementation(libs.core.ktx)
    implementation(libs.splashscreen)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.lifecycle.viewmodel.compose)
    implementation(libs.lifecycle.runtime.compose)
    implementation(libs.activity.compose)

    // Compose (BOM manages versions)
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.graphics)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.material3)
    implementation(libs.compose.material.icons.extended)
    implementation(libs.compose.animation)

    // Navigation
    implementation(libs.navigation.compose)

    // DI — Hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.android.compiler)
    implementation(libs.hilt.navigation.compose)

    // Async & Serialization
    implementation(libs.coroutines.android)
    implementation(libs.kotlin.serialization.json)

    // Persistence
    implementation(libs.datastore.preferences)

    // Google Play
    implementation(libs.play.games)
    implementation(libs.billing.ktx)

    // Debug
    debugImplementation(libs.compose.ui.tooling)
    debugImplementation(libs.compose.ui.test.manifest)

    // Tests
    testImplementation(libs.junit)
    androidTestImplementation(libs.junit.ext)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(platform(libs.compose.bom))
    androidTestImplementation(libs.compose.ui.test.junit4)
}
