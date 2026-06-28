plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.ui"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 31

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    // 1. Link the other SDK modules ([AR1])
    implementation(project(":core"))
    implementation(project(":resources"))
    // 2. Jetpack Compose & Architecture Components ([P4], [AR5])
    implementation(platform(libs.androidx.compose.bom))
    implementation("androidx.compose.ui:ui")
    // Note: We use material3, but we will restrict it to Dark Theme only later
    implementation("androidx.compose.material3:material3")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

    // 3. Photo Picker for attachments ([F2])
    implementation("androidx.activity:activity-compose:1.8.2")

    // 4. Navigation Compose (Phase 4)
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // 5. Material Icons Extended (for icons like AttachFile, CameraAlt, etc.)
    implementation("androidx.compose.material:material-icons-extended")

    // 6. Compose Tooling for @Preview
    debugImplementation("androidx.compose.ui:ui-tooling")
    implementation("androidx.compose.ui:ui-tooling-preview")
}