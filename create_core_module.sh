#!/bin/bash

# Скрипт для создания файловой структуры модуля :core
# Запускать из корневой папки проекта.

echo "🚀 Creating ':core' module structure..."

# 1. Создаем основную папку модуля
mkdir core

# 2. Создаем build.gradle.kts для модуля
touch core/build.gradle.kts

# 3. Определяем базовый путь для исходников для удобства
CORE_SRC_PATH="core/src/main/java/com/example/core"

# 4. Создаем всю вложенную структуру пакетов одной командой
# Флаг -p создает все родительские директории, если их нет.
mkdir -p "$CORE_SRC_PATH/ui"
mkdir -p "$CORE_SRC_PATH/utils"

# 5. Создаем пустые Kotlin-файлы в нужных директориях
touch "$CORE_SRC_PATH/ui/BaseFragment.kt"
touch "$CORE_SRC_PATH/ui/BaseViewModel.kt"
touch "$CORE_SRC_PATH/utils/ViewExtensions.kt"

echo "✅ Module ':core' structure created successfully!"
echo "❗️ IMPORTANT: Don't forget to add ':core' to your settings.gradle.kts file."