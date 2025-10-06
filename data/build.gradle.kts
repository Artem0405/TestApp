plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    kotlin("kapt") // Для Hilt и Room
    id("com.google.dagger.hilt.android")
}

android {
    // 1. Пространство имен (namespace) - обязательно для всех модулей
    // Оно уникально идентифицирует ваш модуль и используется для генерации R-класса.
    namespace = "com.example.data"

    // 2. Версия SDK для компиляции
    // Должна быть такой же, как и в :app модуле, обычно самая последняя стабильная.
    compileSdk = 34

    // 3. Базовая конфигурация
    defaultConfig {
        // Минимальная версия Android, которую будет поддерживать ваше приложение.
        // Тоже должна быть такой же, как в :app модуле.
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // 4. Типы сборки (build types)
    // Обычно для библиотек достаточно release, debug создается по умолчанию.
    buildTypes {
        release {
            isMinifyEnabled = false // В библиотеках обычно не включают обфускацию
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // 5. Опции компиляции
    // Включаем поддержку Java 8+ фич и задаем версию Kotlin JVM.
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    // Hilt
    implementation("com.google.dagger:hilt-android:2.49")
    kapt("com.google.dagger:hilt-compiler:2.49")

    // Retrofit & Gson
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")

    // Room
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1") // для корутин
    kapt("androidx.room:room-compiler:2.6.1")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
}