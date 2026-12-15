# Рука Судьбы — настольная версия на Kotlin (Compose Desktop)

Это JVM-приложение для компьютера (Windows / macOS / Linux). Android Studio можно использовать
как IDE и запускать его Gradle-задачей `run`, но на телефоне и в эмуляторе Android оно не запустится:
это отдельный стек (Compose Desktop, а не Android Compose).

## Что нужно

- JDK 17 (Temurin 17, встроенный JDK Android Studio 17 или любой другой JDK 17).
- Интернет при первой сборке: Gradle 8.14.3 и зависимости Compose скачиваются из Maven Central.

## Арт

Картинки берутся из `public/art` веб-версии. Структура папок:

```
<папка проекта>/
  kotlin/RukaSudby/   <- это открываем в Android Studio
  public/art/         <- арт из веб-версии (из RukaSudby-prototype.zip)
```

Если папки `public/art` рядом нет, положите арт в `kotlin/RukaSudby/src/main/resources/art`
(внутри должны быть папки `bg`, `cards`, `classes`, `foes`, `items`). Без арта игра
запустится, но вместо картинок будут пустые места.

## Запуск в Android Studio

1. `File -> Open` и выберите папку `kotlin/RukaSudby` (туда, где лежит `settings.gradle.kts`).
2. Дождитесь Gradle Sync. Если попросит Gradle JDK: `Settings -> Build, Execution, Deployment ->
   Build Tools -> Gradle -> Gradle JDK` — выберите JDK 17.
3. Справа откройте окно Gradle (или `View -> Tool Windows -> Gradle`):
   `RukaSudby -> Tasks -> application -> run` — двойной клик.
4. Окно игры откроется размером 430×932 (минимальный размер 360×640).

Вместо Gradle-задачи можно сделать конфигурацию запуска: `Run -> Edit Configurations -> + -> Gradle`,
Gradle project: `RukaSudby`, Tasks: `run`.

Если окно чёрное или в логе ошибка OpenGL, добавьте в VM options запуска
`-Dskiko.renderApi=SOFTWARE` (или переменную окружения `JAVA_TOOL_OPTIONS` с тем же значением).

## Запуск из терминала

```
cd kotlin/RukaSudby
./gradlew run
```

На Windows: `gradlew.bat run`. Первый запуск скачает Gradle и зависимости.

## Где лежит сохранение

Забег сохраняется в файл `~/.rukasudby/run.txt` и подхватывается при следующем запуске игры.
