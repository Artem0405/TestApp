#!/bin/bash

echo "🚀 Creating ':data' module structure..."

# Путь к исходникам модуля data
DATA_SRC_PATH="data/src/main/java/com/example/data"

# Создаем папки
mkdir -p "$DATA_SRC_PATH/di"
mkdir -p "$DATA_SRC_PATH/local/entity"
mkdir -p "$DATA_SRC_PATH/remote/model"
mkdir -p "$DATA_SRC_PATH/repository"

# Создаем пустые файлы
touch data/build.gradle.kts

# DI
touch "$DATA_SRC_PATH/di/DatabaseModule.kt"
touch "$DATA_SRC_PATH/di/NetworkModule.kt"
touch "$DATA_SRC_PATH/di/RepositoryModule.kt"

# Local (DB)
touch "$DATA_SRC_PATH/local/AppDatabase.kt"
touch "$DATA_SRC_PATH/local/CoursesDao.kt"
touch "$DATA_SRC_PATH/local/entity/FavoriteCourseEntity.kt"

# Remote (Network)
touch "$DATA_SRC_PATH/remote/ApiService.kt"
touch "$DATA_SRC_PATH/remote/model/Course.kt"
touch "$DATA_SRC_PATH/remote/model/CoursesResponse.kt"

# Repository
touch "$DATA_SRC_PATH/repository/CoursesRepository.kt"

echo "✅ Module ':data' structure created successfully!"