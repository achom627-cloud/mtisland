# Material Capsule (`com.pryshedko.mtisland`)

Декомпилированные исходники Android-приложения **Material Capsule** (v20.9, `versionCode 209`).

## Информация о сборке

- **Package:** `com.pryshedko.mtisland`
- **Version:** `20.9` (`209`)
- **minSdk / targetSdk:** `32` / `36`
- **Инструмент декомпиляции:** `jadx` v1.5.7 (`--export-gradle`)
- **Источники:** `base.apk`, `split_config.arm64_v8a.apk`, `split_config.ru.apk`, `split_config.xxhdpi.apk`

## Структура проекта

```text
.
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/          # Lottie-анимации, лицензии и ресурсы
│       ├── java/            # Декомпилированный Java-код (com/pryshedko/mtisland, defpackage и др.)
│       ├── jniLibs/         # Нативные библиотеки (arm64-v8a)
│       └── res/             # Ресурсы, локализации (включая values-ru), drawable (включая xxhdpi)
├── build.gradle
└── settings.gradle
```

> **Примечание:** Приложение было собрано с обфускацией R8/ProGuard, поэтому значительная часть классов перенесена в пакет `defpackage/`. Код предназначен для анализа и изучения; для повторной сборки потребуется восстановление зависимостей в `app/build.gradle` и исправление артефактов декомпиляции.
