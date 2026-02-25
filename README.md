# Tracker (Habit Tracker)

Небольшое Android-приложение на **Jetpack Compose** для отслеживания привычек: выбор дня в календаре, список привычек на выбранную дату, отметка выполнения и добавление новых.

## Структура проекта (основное)

- `app/` — Android-модуль приложения
  - `src/main/java/com/example/tracker/`
    - `ui/screens/` — экраны приложения
      - `HomeScreen.kt` — главный экран (календарь + список привычек)
      - `AddHabitScreen.kt` — экран добавления привычки
    - `ui/components/` — переиспользуемые UI-компоненты
      - `HabitItem.kt` — элемент списка привычек
      - `AnimatedAddButton.kt` — анимированная кнопка добавления
      - `calendar/CalendarSection.kt` — секция календаря (используется на Home)
    - `data/` — модели и логика данных (привычки, дни календаря и т.п.)

## Требования к анимациям — где выполнены

### 1) `animate[*]AsState` минимум в 2 местах

- `app/src/main/java/com/example/tracker/ui/screens/AddHabitScreen.kt`
  - `animateColorAsState(...)` — анимируется цвет кнопки **Save** (активна/неактивна).
- `app/src/main/java/com/example/tracker/ui/components/HabitItem.kt`
  - `animateFloatAsState(...)` — scale иконки привычки при чекнутом состоянии.
  - `animateColorAsState(...)` — анимации цветов (текст, иконка, чекбокс) при смене состояния.

> Требование выполнено: `animate*AsState` используется в нескольких местах.

### 2) `AnimatedVisibility` с кастомными `enter/exit`

- `app/src/main/java/com/example/tracker/ui/screens/HomeScreen.kt`
  - Пустое состояние: `AnimatedVisibility(visible = habits.isEmpty())`
  - Кастомные переходы: `fadeIn + scaleIn` / `fadeOut + scaleOut`.
- `app/src/main/java/com/example/tracker/ui/screens/AddHabitScreen.kt`
  - Подсказки/сообщения: два `AnimatedVisibility(...)`
  - Кастомные переходы: `fadeIn + slideInVertically` / `fadeOut + slideOutVertically`.
- `app/src/main/java/com/example/tracker/ui/components/HabitItem.kt`
  - Обёртка элемента: `AnimatedVisibility(...)`
  - Кастомные переходы: `fadeIn + expandHorizontally` / `fadeOut + shrinkHorizontally`.

### 3) `updateTransition` для синхронизации 2+ свойств

- `app/src/main/java/com/example/tracker/ui/components/AnimatedAddButton.kt`
  - `updateTransition(targetState = pressed)`
  - На одном transition синхронно анимируются:
    - цвет (`transition.animateColor`),
    - масштаб (`transition.animateFloat`),
    - поворот (`transition.animateFloat`).

### 4) `rememberInfiniteTransition` (пульсация/лоадер)

- `app/src/main/java/com/example/tracker/ui/screens/AddHabitScreen.kt`
  - Пульсация кнопки **Save** через `rememberInfiniteTransition`.
  - Анимируется только **scale** (1f → 1.05f → 1f), без изменения прозрачности.
  - Пульсация активна только когда сохранение доступно (`canSave == true`).

### 5) (Опционально) `Crossfade` или `AnimatedContent`

- `app/src/main/java/com/example/tracker/ui/screens/HomeScreen.kt`
  - `Crossfade(targetState = currentScreen)` — переключение состояния экрана.
  - `AnimatedContent(targetState = habits.isNotEmpty())` — анимация переключения «пусто/есть список».

## Сборка и запуск

Проект собирается стандартно через Gradle/Android Studio.

- Откройте корень проекта в Android Studio.
- Запустите конфигурацию `app` на эмуляторе или устройстве.
