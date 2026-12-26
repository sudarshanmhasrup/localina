# Localina

[![PR check](https://github.com/sudarshanmhasrup/localina/actions/workflows/pr-check.yml/badge.svg)](https://github.com/sudarshanmhasrup/localina/actions/workflows/pr-check.yml)
[![Maven Central](https://img.shields.io/maven-central/v/io.github.sudarshanmhasrup.localina/localina.svg?label=Maven%20Central)](https://search.maven.org/artifact/io.github.sudarshanmhasrup.localina/localina)
![Beta](https://img.shields.io/badge/status-beta-yellow)
[![Kotlin](https://img.shields.io/badge/kotlin-2.3.21-blue.svg?logo=kotlin&logoColor=original)](http://kotlinlang.org)
[![Compose Multiplatform](https://img.shields.io/badge/Compose_Multiplatform-1.11.0-4285F4?style=flat&logo=jetpackcompose&logoColor=original)](https://www.jetbrains.com/compose-multiplatform/)

Localina is a Kotlin Multiplatform library that changes the language of your Compose Multiplatform
app in real time, without an app restart or boilerplate code.

[Try the live demo](https://sudarshanmhasrup.github.io/localina/demo)

## Installation

Add Localina to your module's `build.gradle.kts`:

```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation("io.github.sudarshanmhasrup.localina:localina:1.0.0-beta5")
        }
    }
}
```

<details>
<summary>Using a version catalog?</summary>

Add this to `libs.versions.toml`, then use `implementation(libs.localina)`:

```toml
[versions]
localina = "1.0.0-beta5"

[libraries]
localina = { module = "io.github.sudarshanmhasrup.localina:localina", version.ref = "localina" }
```

</details>

## Usage

**1. Add your translations** in `commonMain/composeResources`, one folder per language:

```
composeResources/
├── values/strings.xml
├── values-hi/strings.xml
└── values-fr/strings.xml
```

**2. Wrap your app** in `LocalinaApp`:

```kotlin
@Composable
fun App() {
    LocalinaApp {
        // Your UI code here
    }
}
```

**3. Change the language** from anywhere, using its language code:

```kotlin
LocaleUpdater.updateLocale(locale = "hi") // Or with a region: "pt-BR"
LocaleUpdater.currentLocale               // "hi", or null while the app follows the system
LocaleUpdater.resetLocale()               // Back to the system language
```

An invalid code throws an `IllegalArgumentException`.

### What happens when the language changes

- **State stays.** Typed text, scroll positions and everything else in `remember` are kept. If you
  compute a text or a format inside `remember`, add `LocaleUpdater.currentLocale` as a key.
- **The layout direction follows the language**, for example right-to-left for Arabic.
- **The choice is remembered** the next time the app starts. To save it yourself, use
  `LocalinaApp(rememberLocale = false)`. On the web it is saved per origin, so apps on the same
  origin share it.

### Extra step for web

Browsers need a small script to switch languages. Add it to the `<head>` of your `index.html`,
before your app's scripts:

```html
<script>
    var currentLanguagesImplementation =
        Object.getOwnPropertyDescriptor(Navigator.prototype, "languages");
    var newLanguagesImplementation = Object.assign({}, currentLanguagesImplementation, {
        get: function () {
            if (window.__customLocale) {
                return [window.__customLocale];
            } else {
                return currentLanguagesImplementation.get.apply(this);
            }
        }
    });

    Object.defineProperty(Navigator.prototype, "languages", newLanguagesImplementation)
</script>
```

## Platforms

| Platform | Targets                             |
|----------|-------------------------------------|
| Android  | `android()`                         |
| iOS      | `iosArm64()`, `iosSimulatorArm64()` |
| Desktop  | `jvm()`                             |
| Web      | `wasmJs()`, `js()`                  |

## Contributing

Contributions are welcome. Read [CONTRIBUTING.md](CONTRIBUTING.md) first, and follow the
[Code of Conduct](CODE_OF_CONDUCT.md). To report a security problem, see [SECURITY.md](SECURITY.md).

## License

Localina is licensed under the [Apache License 2.0](LICENSE).