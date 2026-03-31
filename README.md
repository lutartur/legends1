# Legends

Android-игра. Минимальная версия Android: **11 (API 30)**.

---

## Содержание

- [Требования](#требования)
- [Сборка](#сборка)
- [Структура проекта](#структура-проекта)
- [Архитектура](#архитектура)
- [Зависимости](#зависимости)
- [Локализация](#локализация)
- [Подпись и публикация](#подпись-и-публикация)
- [Версионирование](#версионирование)

---

## Требования

| Инструмент | Версия |
|------------|--------|
| Android Studio | Ladybug 2024.2+ |
| JDK | 17+ |
| Android SDK | API 35 (compileSdk) |
| Gradle | 9.4.1 (wrapper в репозитории) |

---

## Сборка

```bash
# Debug-сборка
./gradlew assembleDebug

# Release AAB для Play Store
./gradlew bundleRelease

# Все тесты
./gradlew test
./gradlew connectedAndroidTest
```

Перед `bundleRelease` необходим файл `keystore.properties` в корне проекта (см. [Подпись и публикация](#подпись-и-публикация)).

### Установка на тестовое устройство

Обязательный порядок действий перед каждой установкой:

```
1. Очистить     ./gradlew clean
2. Синк         ./gradlew --refresh-dependencies
3. Сборка APK   ./gradlew assembleRelease
4. Коммит       git add / git commit → проверить warn/errors → устранить
                ↑ при наличии ошибок вернуться к шагу 1
5. Установка    adb install -r app/build/outputs/apk/release/app-release.apk
```

Шаги 1–4 повторяются до чистого коммита. Установка (шаг 5) — только после коммита без ошибок.

Быстрый запуск через скрипт (см. `scripts/deploy-test.sh`):
```bash
./scripts/deploy-test.sh
```

---

## Структура проекта

```
legends1/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/legends/game/
│   │   │   │   ├── LegendApplication.kt       # Hilt entry point
│   │   │   │   ├── MainActivity.kt            # Единственная Activity
│   │   │   │   ├── di/                        # Hilt модули
│   │   │   │   │   └── AppModule.kt
│   │   │   │   ├── engine/                    # Игровой движок
│   │   │   │   │   ├── GameEngine.kt          # Singleton, владеет GameLoop
│   │   │   │   │   ├── GameLoop.kt            # Coroutine-based, 60 FPS
│   │   │   │   │   ├── GameState.kt           # GamePhase + GameSnapshot
│   │   │   │   │   ├── entity/
│   │   │   │   │   │   └── Entity.kt          # ECS — идентификатор сущности
│   │   │   │   │   └── system/
│   │   │   │   │       ├── PhysicsSystem.kt
│   │   │   │   │       └── RenderSystem.kt
│   │   │   │   ├── domain/                    # Бизнес-логика (чистый Kotlin)
│   │   │   │   │   ├── model/
│   │   │   │   │   │   ├── GameResult.kt
│   │   │   │   │   │   ├── Player.kt
│   │   │   │   │   │   └── Settings.kt
│   │   │   │   │   ├── repository/            # Интерфейсы
│   │   │   │   │   │   ├── GameRepository.kt
│   │   │   │   │   │   ├── PlayerRepository.kt
│   │   │   │   │   │   └── SettingsRepository.kt
│   │   │   │   │   └── usecase/
│   │   │   │   │       ├── GetLeaderboardUseCase.kt
│   │   │   │   │       ├── GetSettingsUseCase.kt
│   │   │   │   │       ├── SaveGameResultUseCase.kt
│   │   │   │   │       └── SaveSettingsUseCase.kt
│   │   │   │   ├── data/                      # Реализации репозиториев, I/O
│   │   │   │   │   ├── local/preferences/
│   │   │   │   │   │   └── GamePreferences.kt # DataStore
│   │   │   │   │   └── repository/
│   │   │   │   │       ├── GameRepositoryImpl.kt
│   │   │   │   │       ├── PlayerRepositoryImpl.kt
│   │   │   │   │       └── SettingsRepositoryImpl.kt
│   │   │   │   └── presentation/              # UI — только Compose
│   │   │   │       ├── components/
│   │   │   │       │   └── LegendButton.kt
│   │   │   │       ├── navigation/
│   │   │   │       │   ├── NavGraph.kt
│   │   │   │       │   └── Routes.kt
│   │   │   │       ├── theme/
│   │   │   │       │   ├── Color.kt
│   │   │   │       │   ├── Shape.kt
│   │   │   │       │   ├── Theme.kt
│   │   │   │       │   └── Type.kt
│   │   │   │       └── screens/
│   │   │   │           ├── game/
│   │   │   │           │   ├── GameHud.kt
│   │   │   │           │   ├── GameScreen.kt
│   │   │   │           │   └── GameViewModel.kt
│   │   │   │           ├── leaderboard/
│   │   │   │           │   ├── LeaderboardScreen.kt
│   │   │   │           │   └── LeaderboardViewModel.kt
│   │   │   │           ├── menu/
│   │   │   │           │   ├── MenuScreen.kt
│   │   │   │           │   └── MenuViewModel.kt
│   │   │   │           └── settings/
│   │   │   │               ├── SettingsScreen.kt
│   │   │   │               └── SettingsViewModel.kt
│   │   │   ├── res/
│   │   │   │   ├── values/          # English (default)
│   │   │   │   ├── values-ru/       # Русский
│   │   │   │   ├── values-de/       # Deutsch
│   │   │   │   ├── values-fr/       # Français
│   │   │   │   ├── values-es/       # Español
│   │   │   │   ├── values-it/       # Italiano
│   │   │   │   └── xml/
│   │   │   │       └── locales_config.xml
│   │   │   └── AndroidManifest.xml
│   │   ├── test/                    # Unit-тесты (JVM)
│   │   └── androidTest/             # Instrumented-тесты (устройство/эмулятор)
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── gradle/
│   └── libs.versions.toml           # Version catalog — единый источник версий
├── _helpers/                        # Git-ignored. Материалы для Play Store
│   └── store/
│       ├── listings/                # Тексты (title, описания, what's new)
│       └── graphics/                # Иконка, баннер, скриншоты
├── keystore/                        # Git-ignored. Только локально
├── scripts/
│   └── deploy-test.sh               # Сборка + установка на тестовое устройство
├── GAME_SPEC.md                     # Игровая спецификация
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── keystore.properties              # Git-ignored. Только локально
```

---

## Архитектура

### Слои

```
presentation  ──►  domain  ◄──  data
     │                             │
     └──────────  engine  ──────────┘
```

| Слой | Содержимое | Зависимости |
|------|-----------|-------------|
| `engine` | GameEngine, GameLoop, ECS-системы | только Kotlin + Coroutines |
| `domain` | модели, интерфейсы репозиториев, use-cases | только Kotlin |
| `data` | реализации репозиториев, DataStore, Play Games | domain |
| `presentation` | Compose UI, ViewModels, навигация | domain, engine |

### Ключевые решения

- **GameEngine** — `@Singleton`, переживает пересоздание ViewModel при повороте экрана
- **GameLoop** — coroutine, fixed timestep 60 FPS, останавливается при `onCleared()`
- **GameSnapshot** — иммутабельный `data class`, передаётся в UI через `StateFlow`
- **Навигация** — type-safe маршруты через `@Serializable` (Navigation 2.8+)
- **DI** — Hilt, все зависимости через `@Inject`, `@Binds` в `AppModule`

---

## Зависимости

Все версии управляются через `gradle/libs.versions.toml`.

### Плагины

| Плагин | Версия |
|--------|--------|
| Android Gradle Plugin | 9.1.0 |
| Kotlin | 2.3.20 |
| KSP | 2.3.6 |
| Hilt | 2.57.1 |

### Основные библиотеки

| Библиотека | Версия | Назначение |
|-----------|--------|-----------|
| Compose BOM | 2026.03.00 | Управляет версиями всех Compose-артефактов |
| Material 3 | (BOM) | UI-компоненты, тема, Material You |
| Navigation Compose | 2.9.7 | Type-safe навигация |
| Hilt Android | 2.57.1 | Dependency Injection |
| Hilt Navigation Compose | 1.3.0 | `hiltViewModel()` в Compose |
| Lifecycle / ViewModel | 2.10.0 | ViewModel, StateFlow, `collectAsStateWithLifecycle` |
| Activity Compose | 1.13.0 | `enableEdgeToEdge`, `setContent` |
| Core KTX | 1.18.0 | Android extensions |
| Core Splashscreen | 1.2.0 | Splash Screen API |
| Coroutines Android | 1.10.2 | Асинхронность, игровой цикл |
| kotlinx.serialization | 1.10.0 | Сериализация, навигационные маршруты |
| DataStore Preferences | 1.2.1 | Хранение настроек |
| Play Services Games v2 | 21.0.0 | Достижения, таблица рекордов |
| Billing KTX | 8.3.0 | Внутриигровые покупки |

### Тестирование

| Библиотека | Версия |
|-----------|--------|
| JUnit 4 | 4.13.2 |
| AndroidX Test JUnit | 1.2.1 |
| Espresso Core | 3.6.1 |
| Compose UI Test | (BOM) |

---

## Локализация

Поддерживаемые языки:

| Код | Язык | strings.xml | Play Store описание |
|-----|------|-------------|---------------------|
| en  | English | ✅ | 🔲 |
| ru  | Русский | ✅ | 🔲 |
| de  | Deutsch | ✅ | 🔲 |
| fr  | Français | ✅ | 🔲 |
| es  | Español | ✅ | 🔲 |
| it  | Italiano | ✅ | 🔲 |

**Правило:** весь текст интерфейса — только через `stringResource(R.string.*)`, никакого хардкода.
Добавление нового языка: новая папка `values-{код}/strings.xml` + описание в `store/listings/{код}/` + строка в `locales_config.xml` + код в `resourceConfigurations`.

---

## Подпись и публикация

### Локальная разработка

Создать `keystore.properties` в корне проекта (файл git-ignored):

```properties
storeFile=keystore/upload-keystore.jks
storePassword=<пароль>
keyAlias=upload
keyPassword=<пароль>
```

### CI/CD

Те же значения передаются через переменные окружения:

```
KEYSTORE_FILE
KEYSTORE_PASSWORD
KEY_ALIAS
KEY_PASSWORD
```

Env vars имеют приоритет над `keystore.properties`.

### Сертификат

Upload-сертификат зарегистрирован в Google Play Console.
При компрометации ключа — обращаться в поддержку Play для замены upload-ключа.

### Публикация

```bash
./gradlew bundleRelease
# Артефакт: app/build/outputs/bundle/release/app-release.aab
```

Загружать `.aab` в Play Console → выбранный трек (Internal / Alpha / Beta / Production).

---

## Версионирование

Версия задаётся в `app/build.gradle.kts`:

```kotlin
versionCode = 1      // целое число, монотонно растёт с каждым релизом
versionName = "1.0.0" // semver: MAJOR.MINOR.PATCH
```

**Правило:** при каждом повышении версии обязательно обновлять `CHANGELOG.md`:
- раздел `[Unreleased]` → новый раздел `[x.y.z] — YYYY-MM-DD`
- содержимое "Что нового" копируется в Play Console при публикации

История релизов: см. [CHANGELOG.md](CHANGELOG.md).
