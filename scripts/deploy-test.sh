#!/usr/bin/env bash
# deploy-test.sh — сборка и установка релизного APK на тестовое устройство.
#
# Порядок:
#   1. Очистка проекта
#   2. Синк зависимостей
#   3. Сборка release APK
#   4. Проверка коммита (warn/errors)
#   5. Установка на устройство через adb
#
# При наличии ошибок на любом шаге — скрипт останавливается.

set -euo pipefail

GRADLEW="./gradlew"
APK_PATH="app/build/outputs/apk/release/app-release.apk"

echo ""
echo "▶ Шаг 1 — Очистка проекта"
$GRADLEW clean

echo ""
echo "▶ Шаг 2 — Синк зависимостей"
$GRADLEW --refresh-dependencies dependencies > /dev/null

echo ""
echo "▶ Шаг 3 — Сборка release APK"
$GRADLEW assembleRelease

echo ""
echo "▶ Шаг 4 — Проверка lint"
$GRADLEW lint
LINT_REPORT="app/build/reports/lint-results-release.html"
if [ -f "$LINT_REPORT" ]; then
    echo "   Отчёт lint: $LINT_REPORT"
fi

echo ""
echo "▶ Шаг 4 — Состояние git"
git status
echo ""
echo "   Введите сообщение коммита (пустое — пропустить коммит):"
read -r COMMIT_MSG
if [ -n "$COMMIT_MSG" ]; then
    git add -p
    git commit -m "$COMMIT_MSG"
fi

echo ""
echo "▶ Шаг 5 — Проверка подключённых устройств"
adb devices -l

DEVICE_COUNT=$(adb devices | grep -c "device$" || true)
if [ "$DEVICE_COUNT" -eq 0 ]; then
    echo "   ✗ Устройство не найдено. Подключите устройство и повторите."
    exit 1
fi

echo ""
echo "▶ Шаг 5 — Установка APK"
adb install -r "$APK_PATH"

echo ""
echo "✓ Готово. APK установлен на устройство."
