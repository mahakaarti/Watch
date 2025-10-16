import org.gradle.kotlin.dsl.implementation

plugins {
    alias(libs.plugins.android.application)      // Android application plugin
    alias(libs.plugins.kotlin.android)           // Kotlin Android plugin
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.paperback.watch"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.paperback.watch"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3"
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    // Compose BOM
    implementation(platform("androidx.compose:compose-bom:2024.09.00"))
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.6")
    implementation("androidx.compose.material3:material3:1.2.1")

    // Compose libraries
    implementation ("androidx.compose.ui:ui")
    implementation( "androidx.compose.material:material")
    implementation ("androidx.compose.ui:ui-tooling-preview")
    implementation(libs.androidx.runtime.livedata)
    implementation(libs.foundation.layout)
    debugImplementation ("androidx.compose.ui:ui-tooling")

    // Compose Activity support
    implementation ("androidx.activity:activity-compose:1.9.2")

// Activity support for Compose (gives you setContent)
    implementation ("androidx.activity:activity-compose:1.9.2")
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.runtime)
    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.foundation.layout)
    implementation(libs.androidx.foundation)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}