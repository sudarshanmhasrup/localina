# Changelog

This file lists every release of the library, newest first, so users can see what changed before
they upgrade. A maintainer adds an entry in each release pull request. The format follows
[Keep a Changelog](https://keepachangelog.com) and versions follow
[Semantic Versioning](https://semver.org).

## [Unreleased]

## [1.0.0-beta5] - 2026-12-26

Versions `1.0.0-beta3` and `1.0.0-beta4` never reached Maven Central, so this release follows
`1.0.0-beta2` there.

### Added

- `LocaleUpdater.currentLocale` to read the chosen language.
- `LocaleUpdater.resetLocale()` to go back to the system language.
- The chosen language is remembered the next time the app starts. Turn it off with
  `LocalinaApp(rememberLocale = false)`.
- The layout direction follows the language, for example right-to-left for Arabic.
- Tests for the library.

### Changed

- **Breaking:** `updateLocale` throws an `IllegalArgumentException` for an invalid language code.

### Fixed

- Changing the language no longer resets the state of the UI, such as typed text and scroll
  positions.
- Codes with an underscore, such as `pt_BR`, work on Android and Desktop too.
- On iOS, Localina no longer removes the language the user picked for the app in Settings.
- Releases are published to Maven Central without a manual step.

### Removed

- **Breaking:** the `Locale` enum. Pass the code instead: `updateLocale("hi")`.
- **Breaking:** the `ExperimentalLocalinaApi` annotation and its misspelled package.

## [1.0.0-beta4] - 2026-12-04

### Changed

- Updated Compose Multiplatform, Kotlin Coroutines and the Android Gradle Plugin.

### Removed

- The `iosX64` target.

Earlier releases (`1.0.0-alpha` to `1.0.0-beta3`) are listed on the
[releases page](https://github.com/sudarshanmhasrup/localina/releases).