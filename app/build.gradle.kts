import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

// AI tutor endpoint — preserved from the existing ChemAI Cloudflare Worker.
// Never hardcode secrets. Override with -PCHEMAI_ENDPOINT=... or in local.properties.
val chemAiEndpoint: String = (project.findProperty("CHEMAI_ENDPOINT") as String?)
    ?: "https://chemai-backend.ilomuanyaobi.workers.dev/chat"

android {
    namespace = "com.chemai.learn"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.chemai.learn"
        minSdk = 24          // Android 7.0 — supports the target Huawei Y7 Pro 2019 (8.1 / API 27)
        targetSdk = 35
        versionCode = 3
        versionName = "3.0.0-stage3"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables { useSupportLibrary = true }
    }

    buildTypes {
        debug {
            isMinifyEnabled = false
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            // Signing is intentionally NOT configured here. Provide an external
            // keystore at build time (CI secrets / keystore.properties). Never commit keys.
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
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

    // Keep APK small for low-memory devices.
    androidResources {
        generateLocaleConfig = false
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.kotlinx.coroutines.android)

    // Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.core)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // Room
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    // DataStore
    implementation(libs.androidx.datastore.preferences)

    // Unit tests (JVM)
    testImplementation(libs.junit)
    testImplementation(libs.org.json)

    // Instrumented tests
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}

// Expose the endpoint to the app at compile time.
androidComponents {
    onVariants { variant ->
        variant.buildConfigFields?.put(
            "CHEMAI_ENDPOINT",
            com.android.build.api.variant.BuildConfigField(
                "String",
                "\"$chemAiEndpoint\"",
                "Preserved Cloudflare Worker endpoint for the ChemAI tutor"
            )
        )
    }
}
