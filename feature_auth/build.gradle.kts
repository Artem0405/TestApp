plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    kotlin("kapt") // Нужен для Hilt
    id("com.google.dagger.hilt.android")
}

android {
    // 1. Уникальное пространство имен для этого модуля
    namespace = "com.example.feature_auth"

    // 2. Версия SDK для компиляции (такая же, как в других модулях)
    compileSdk = 34

    // 3. Базовая конфигурация (такая же, как в других модулях)
    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // 4. Типы сборки (можно просто скопировать из другого модуля)
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // 5. Опции компиляции (стандартные)
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }

    // 6. Включаем ViewBinding
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(project(":core")) // Зависимость от модуля core

    // Hilt, ViewModel, Navigation
    implementation("com.google.dagger:hilt-android:2.49")
    kapt("com.google.dagger:hilt-compiler:2.49")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.7")

    // UI
    implementation("androidx.fragment:fragment-ktx:1.6.2")
    implementation("com.google.android.material:material:1.11.0")
}