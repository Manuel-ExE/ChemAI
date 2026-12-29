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
        versionCode = 4
        versionName = "4.0.0-stage4"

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

    // Robolectric Room-migration tests (Stage 6.2-D.3B) run on the JVM but
    // need the merged Android resources/assets on the test classpath.
    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }

    // MigrationTestHelper loads exported schemas from test assets at
    // `schemas/<database-class-name>/<version>.json`. Point the unit-test
    // assets at app/schemas (committed v4) — the v3 fixture is copied into
    // the same tree below from src/test/resources.
    sourceSets {
        getByName("test") {
            assets.srcDirs("$projectDir/schemas", "src/test/resources")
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
    // Room migration tests on the JVM (Stage 6.2-D.3B): Robolectric provides
    // the Android SQLite/Context environment; room-testing provides
    // MigrationTestHelper. Test-only — never shipped in the APK.
    testImplementation(libs.robolectric)
    // Robolectric's SDK runtime is fetched through Gradle (not Robolectric's
    // own Maven fetcher) so CI downloads are cached/reliable; sqlite-jdbc
    // backs the in-JVM SQLite used by the migration tests.
    testImplementation(libs.robolectric.android.all)
    testImplementation(libs.sqlite.jdbc)
    testImplementation(libs.androidx.room.testing)
    testImplementation(libs.androidx.test.core)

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

// Export Room schemas under app/schemas/ (committed; Stage 6.2-D.3B requires
// the updated v4 schema to be exported and committed). The KSP extension is
// registered lazily per compilation by the KSP plugin, so it is configured
// here in afterEvaluate where it exists.
afterEvaluate {
    extensions.configure<com.google.devtools.ksp.gradle.KspExtension> {
        arg("room.schemaLocation", "$projectDir/schemas")
    }
}
