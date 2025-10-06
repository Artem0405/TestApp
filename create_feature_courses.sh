#!/bin/bash

echo "🚀 Creating ':feature_courses' module structure..."

# Пути к исходникам и ресурсам
COURSES_SRC_PATH="feature_courses/src/main/java/com/example/feature_courses"
COURSES_RES_PATH="feature_courses/src/main/res"

# Создаем папки для Kotlin-файлов
mkdir -p "$COURSES_SRC_PATH/ui/adapter"
mkdir -p "$COURSES_SRC_PATH/ui/main"
mkdir -p "$COURSES_SRC_PATH/ui/favorites"
mkdir -p "$COURSES_SRC_PATH/ui/account"

# Создаем папки для ресурсов
mkdir -p "$COURSES_RES_PATH/layout"
mkdir -p "$COURSES_RES_PATH/navigation"

# Создаем пустые файлы
touch feature_courses/build.gradle.kts

# UI -> Adapter
touch "$COURSES_SRC_PATH/ui/adapter/CourseAdapterDelegate.kt"

# UI -> Main Screen
touch "$COURSES_SRC_PATH/ui/main/MainFragment.kt"
touch "$COURSES_SRC_PATH/ui/main/MainViewModel.kt"
touch "$COURSES_SRC_PATH/ui/main/CoursesUiState.kt"

# UI -> Favorites Screen
touch "$COURSES_SRC_PATH/ui/favorites/FavoritesFragment.kt"
touch "$COURSES_SRC_PATH/ui/favorites/FavoritesViewModel.kt"

# UI -> Account Screen
touch "$COURSES_SRC_PATH/ui/account/AccountFragment.kt"

# Layouts
touch "$COURSES_RES_PATH/layout/fragment_main.xml"
touch "$COURSES_RES_PATH/layout/fragment_favorites.xml"
touch "$COURSES_RES_PATH/layout/fragment_account.xml"
touch "$COURSES_RES_PATH/layout/item_course.xml"

# Navigation
touch "$COURSES_RES_PATH/navigation/courses_nav_graph.xml"

echo "✅ Module ':feature_courses' structure created successfully!"