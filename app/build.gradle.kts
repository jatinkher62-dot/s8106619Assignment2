plugins {
    alias(libs.plugins.android.application)

    // Required because AGP built-in Kotlin is disabled.
    id("org.jetbrains.kotlin.android")

    // Hilt dependency injection.
    id("com.google.dagger.hilt.android")

    // Hilt code generation.
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.example.fitnessappnew"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.fitnessappnew"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        jvmToolchain(17)
    }
}
hilt {
    enableAggregatingTask = false
}

dependencies {

    // Core Android UI libraries
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.13.0")
    implementation("androidx.activity:activity:1.12.2")
    implementation("androidx.constraintlayout:constraintlayout:2.2.1")

    // RecyclerView displays the dashboard API entities
    implementation("androidx.recyclerview:recyclerview:1.4.0")

    // Retrofit performs API requests
    implementation("com.squareup.retrofit2:retrofit:3.0.0")

    // Gson converts JSON responses into Kotlin objects
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")

    // Displays API requests and responses in Logcat
    implementation("com.squareup.okhttp3:logging-interceptor:5.1.0")

    // Hilt dependency injection
    implementation("com.google.dagger:hilt-android:2.60.1")
    ksp("com.google.dagger:hilt-compiler:2.60.1")

    // ViewModel and LiveData architecture components
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.9.4")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.9.4")
    implementation("androidx.activity:activity-ktx:1.12.2")

    // Kotlin coroutines for background API requests
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")

    // Local unit-testing libraries
    testImplementation("junit:junit:4.13.2")
    testImplementation("io.mockk:mockk:1.14.7")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
    testImplementation("androidx.arch.core:core-testing:2.2.0")

    // Instrumented testing libraries
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
}