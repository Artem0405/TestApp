#!/bin/bash

# Скрипт для добавления недостающей структуры 'res' в модули.
# Он безопасен для повторного запуска.

echo "🔍 Проверяем модули на наличие папки 'res'..."

# Перечислите все модули, которые нужно проверить
# Модули app, feature_auth и feature_courses можно убрать из списка,
# так как у них 'res' уже должен быть.
MODULES_TO_CHECK=("core" "data")

# Цикл по всем модулям в списке
for module in "${MODULES_TO_CHECK[@]}"; do
  # Проверяем, существует ли папка модуля
  if [ -d "$module" ]; then
    RES_PATH="$module/src/main/res"

    # Проверяем, существует ли папка res внутри модуля
    if [ ! -d "$RES_PATH" ]; then
      echo "🟡 Папка 'res' не найдена в модуле '$module'. Создаем..."

      # Создаем всю необходимую структуру папок одной командой
      mkdir -p "$RES_PATH/values"
      mkdir -p "$RES_PATH/layout"
      mkdir -p "$RES_PATH/drawable"
      mkdir -p "$RES_PATH/xml"
      mkdir -p "$RES_PATH/menu"
      mkdir -p "$RES_PATH/font"

      echo "✅ Структура 'res' успешно создана в модуле '$module'!"
    else
      echo "☑️ Папка 'res' уже существует в модуле '$module'. Пропускаем."
    fi
  else
    echo "⚠️ Модуль '$module' не найден в текущей директории. Пропускаем."
  fi
done

echo "✨ Проверка завершена."