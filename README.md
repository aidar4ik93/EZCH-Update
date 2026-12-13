# EZCH Launcher AI 0.49.1 / Update 1.8.2

## Установка EZCH Update через Downloader

Откройте **Downloader by AFTVnews** на Android TV или Google TV, введите код **`6368157`** и нажмите **Go**. После загрузки подтвердите установку в Android.

Код открывает APK **EZCH Update 1.9.5 для Android TV** (`com.example.ezchupdate.tvtest`). Ссылка привязана к этому выпуску.

[Код AFTVnews](https://aftv.news/6368157) · [Релиз EZCH Update 1.9.5](https://github.com/aidar4ik93/EZCH-Update/releases/tag/v1.9.5)

<!-- ezch-launcher-current -->
## Актуальный лаунчер и голос Евы

[Classic и Scene 0.57.11 + Baya 1.0.2](https://github.com/aidar4ik93/EZCH-Update/releases/tag/v0.57.11): ARMv7/ARM64, прежняя подпись EZCH, автоматические ударения и согласованная интонация для русских ответов. APK, исходники и SHA-256 находятся в релизе. В каталоге EZCH Update доступен выбор Classic/Scene и отдельный голосовой пакет.

[Установка и ограничения](docs/releases/EZCH_0.57.11_RU.md) · [Отчёт проверок](docs/releases/BAYA_STYLE_0.57.11_RU.md).
<!-- /ezch-launcher-current -->


Launcher: 0.49.1-EVA / versionCode 111, пакет `com.example.homeezch.usb`. Update: 1.8.2 / versionCode 32. [Результаты проверки Update и ограничения](docs/UPDATE_1_8_2_TEST_REPORT_RU.md). В Update есть непройденный автоматический тест пульта; версия публикуется как предварительная, без утверждения полной готовности.

[EZCH Launcher 0.56.0 Classic и Scene](https://github.com/aidar4ik93/EZCH-Update/releases/tag/v0.56.0) · [EZCH Update 1.9.1](https://github.com/aidar4ik93/EZCH-Update/releases/tag/v1.9.1) · [Google Drive Apps](https://drive.google.com/drive/folders/1lC9hjcz7phWG-fQADjO54aH9Wg2RPrrB).

Актуальные APK и архив исходников лаунчера на Google Drive размещаются в папке Apps аккаунта Haier Club. Синхронизация каталога берёт APK из этой папки.

По умолчанию пакет `com.example.ezchupdate.tvtest`; `-PezchLegacyUpdate=true` собирает прежний `com.example.ezchupdate`. Для подписи второго варианта сценарий `scripts/build-release.ps1` принимает `-LegacyUpdate`. Выбирать пакет по существующей установке. Приватные ключи в исходники не входят.

Модули `launcher`, `eva-core`, `eva-llm` перенесены из рабочей сборки Claude 0.49.1; включены JNI/llama.cpp и встроенная русская модель Vosk. [Описание 0.49.1](docs/RELEASE_0.49.1_RU.md). Проверки Homatics, приведённые в описании, переданы Claude и владельцем; GPT отдельно проверил хеш и штатную подпись APK. Историческое описание старых выпусков ниже сохранено для справки.

## Исторический выпуск Launcher 0.26 / Update 1.6.4

Выпуск 0.26 основан на восстановленных исходниках Launcher 0.25. [Изменения, проверки и ограничения 0.26](RELEASE_0.26_RU.md).

Launcher: `com.example.homeezch.usb`, versionCode 27, versionName 0.26-USB. Update: `com.example.ezchupdate.tvtest`, versionCode 25, versionName 1.6.4. Android 8.0+ (API 26), штатные HOME/TV/file/installation API.

Источники раскрываются последовательным горизонтальным рядом. Автоматически показываются объявленные системой входы и доступные накопители; ручные ярлыки добавляются в настройках. Верхняя шестерёнка раскрывает компактные настройки. Auto выбирает Lite при RAM ≤ 1,5 ГиБ или признаке low-RAM. Погода MET Norway сохраняет последний прогноз и соблюдает ограничения запросов.

## Сборка и проверка

JDK 17+, Android SDK Platform 37.0, Build Tools 36.0.0. Локальный сценарий определяет JDK Android Studio и SDK:

```powershell
./scripts/build.ps1
```

Собираются debug APK обоих приложений, Android-тесты, JVM-тесты обоих модулей и lint. На подготовленном эмуляторе:

```powershell
./gradlew.bat :launcher:connectedDebugAndroidTest :app:connectedDebugAndroidTest
```

Подпись выпуска использует существующий локальный каталог владельца с `ezch-update-release.jks` и необходимыми свойствами. Приватный ключ и пароли не входят в исходники:

```powershell
./scripts/build-release.ps1 -Module launcher -SigningProject C:\Path\To\PrivateSigning -Output ./dist/EZCH_Launcher_0.26_USB.apk
./scripts/build-release.ps1 -Module app -SigningProject C:\Path\To\PrivateSigning -Output ./dist/EZCH_Update_1.6.4.apk
```

Скрипт проверяет сертификат, packageName, фактические versionCode/versionName и выравнивание APK. Сертификат выпуска: `ea0e9a1aad77b1fb42f32644a7386131ceed43e07464dcde22754691e70cc602`. Debug APK имеет отдельный пакет с суффиксом `.debug` и не заменяет release.

## Установка

Скопируйте подписанный APK Launcher на USB и откройте его штатным установщиком телевизора. При совпадении пакета и подписи он обновит прежнюю установку с сохранением данных. После открытия подтвердите доступный системный выбор HOME. На ограниченной прошивке помощник показывает фактическое состояние; дополнительная служба Home включается только через Android владельцем.

Магазин и проводник входят в Launcher; отдельный Update необязателен. Загрузка APK не считается успешной установкой: очередь ждёт фактического результата PackageInstaller и системного подтверждения.

## Каталог и публикация

[Скачать Launcher 0.26 USB](https://github.com/aidar4ik93/EZCH-Update/releases/tag/v0.26-usb). [Скачать Update 1.6.4](https://github.com/aidar4ik93/EZCH-Update/releases/tag/v1.6.4).

Оба APK опубликованы и скачаны по публичным ссылкам; размеры и SHA-256 совпадают с подписанными локальными файлами. `apps.json` и две встроенные копии обновлены до этих версий. Остальные приложения каталога сохранены. Исходный код объединён в main через [PR #3](https://github.com/aidar4ik93/EZCH-Update/pull/3); [итоговые проверки сборки, Android TV и Google TV](https://github.com/aidar4ik93/EZCH-Update/actions/runs/38239745435) прошли.

Встроенный каталог в опубликованном APK является снимком на момент сборки; при подключении к сети приложение получает актуальный каталог из main. Изменение каталога после публикации не меняет подписанный APK.

## Поддержка и пределы проверки

[Telegram проекта](https://t.me/+huiJDfK5jdA4NzQy). [Полный отчёт 0.26](RELEASE_0.26_RU.md).

Физическая приставка во время этой работы недоступна. Доступность HOME, HDMI, тюнера и профиль Bluetooth определяется прошивкой. Подтверждённая подпись не гарантирует отсутствие внешнего предупреждения Play Protect. Результаты эмулятора не объявляются физическим тестом или доказательством 60 FPS.
