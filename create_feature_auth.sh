#!/bin/bash

echo "🚀 Creating ':feature_auth' module structure..."

# Пути к исходникам и ресурсам
AUTH_SRC_PATH="feature_auth/src/main/java/com/example/feature_auth"
AUTH_RES_PATH="feature_auth/src/main/res"

# Создаем папки
mkdir -p "$AUTH_SRC_PATH/ui"
mkdir -p "$AUTH_RES_PATH/layout"
mkdir -p "$AUTH_RES_PATH/navigation"

# Создаем пустые файлы
touch feature_auth/build.gradle.kts

# Kotlin-файлы
touch "$AUTH_SRC_PATH/ui/LoginFragment.kt"
touch "$AUTH_SRC_PATH/ui/LoginViewModel.kt"
touch "$AUTH_SRC_PATH/ui/LoginEvent.kt"

# XML-файлы
touch "$AUTH_RES_PATH/layout/fragment_login.xml"
touch "$AUTH_RES_PATH/navigation/auth_nav_graph.xml"

echo "✅ Module ':feature_auth' structure created successfully!"