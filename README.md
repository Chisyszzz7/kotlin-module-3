# Kotlin — модуль 3

- **F1Catalog** — каталог пилотов и команд Формулы-1 сезона 2026.
- **TodoList** — приложение для ведения списка задач.

## Запуск

Для сборки нужны JDK 17 и Android SDK Platform 35. Для запуска подойдёт эмулятор с Android 8.0 (API 26) или новее.

1. Открой папку `F1Catalog` или `TodoList` как отдельный проект в Android Studio.
2. Дождись завершения Gradle Sync.
3. Выбери Android-эмулятор и нажми **Run**.

Чтобы собрать отладочную версию из терминала Windows, выполни в папке выбранного проекта:

```powershell
.\gradlew.bat assembleDebug
```

## Тесты TodoList

Выполни команды из папки `TodoList`:

```powershell
# Модульные тесты
.\gradlew.bat testDebugUnitTest

# UI-тесты на запущенном эмуляторе
.\gradlew.bat connectedDebugAndroidTest
```

## Источники и лицензия F1Catalog

- [Formula 1 — пилоты и команды на старте сезона 2026](https://www.formula1.com/en/latest/article/2026-line-ups-confirmed-in-full-who-is-on-the-grid-for-next-season.3TyLfOUjOwpBKOp3KX1PiS)
- [FIA — зачёт пилотов и команд за сезон 2026](https://www.fia.com/events/fia-formula-one-world-championship/season-2026/2026-classifications)
- [OFL.txt — лицензия шрифта](F1Catalog/OFL.txt)
