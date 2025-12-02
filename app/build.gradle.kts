plugins {

    id("com.android.application")

}

android {
    namespace = "com.example.motivapp"
    compileSdk = 36 // ← CORRECTION: utilisez "compileSdk = 34" au lieu de "compileSdk { version = release(36) }"

    defaultConfig {
        applicationId = "com.example.motivapp"
        minSdk = 26
        targetSdk = 36  // ← METTEZ À JOUR vers 34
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
}

dependencies {
    implementation(libs.appcompat)
    implementation("com.google.android.material:material:1.9.0")
// ← OBLIGATOIRE
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}