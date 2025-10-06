// Указываем, какие плагины используем. Убираем Compose, добавляем Hilt и SafeArgs.
plugins {
    // alias(libs.plugins.android.application) - можно оставить, если используете Version Catalog
    id("com.android.application")
    // alias(libs.plugins.kotlin.android)
    id("org.jetbrains.kotlin.android")
    kotlin("kapt") // Добавляем KAPT для Hilt и Room
    id("com.google.dagger.hilt.android") // Добавляем Hilt
    id("androidx.navigation.safeargs.kotlin") // Добавляем Navigation Safe Args
}

android {
    namespace = "com.example.coursesapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.coursesapp"
        minSdk = 24
        targetSdk = 34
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
        // Вернемся к Java 8 для совместимости со всеми модулями
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    // Убираем buildFeatures для Compose и добавляем для ViewBinding
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // ЗАВИСИМОСТИ ОТ НАШИХ МОДУЛЕЙ
    implementation(project(":core"))
    implementation(project(":data"))
    implementation(project(":feature_auth"))
    implementation(project(":feature_courses"))

    // --- Убираем все зависимости Compose ---
    // --- Добавляем зависимости, необходимые для ТЗ ---

    // Kotlin & Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // AndroidX & UI (для XML верстки)
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0") // Ключевая библиотека для UI
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.fragment:fragment-ktx:1.6.2")

    // Lifecycle & ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")

    // Hilt (Dependency Injection)
    implementation("com.google.dagger:hilt-android:2.49")
    kapt("com.google.dagger:hilt-compiler:2.49")

    // Navigation Component (для навигации между XML-фрагментами)
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.7")

    // Тестовые зависимости (можно оставить как есть, но убрать compose-тесты)
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}