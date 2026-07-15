# Compose Template

A modern, multi-module Jetpack Compose Android app template — the scaffolding of a real production
app (dynamic theming, DI, navigation, DataStore-backed settings, CI) with all of the
image-editing-specific functionality stripped out.

This template started life as [ImageToolbox](https://github.com/t8rin/ImageToolbox) by
[T8RIN](https://github.com/t8rin) (Apache-2.0). Its ~60 feature modules and image-processing
libraries were removed, keeping only the architectural shell and four example feature modules.
See [LICENSE](LICENSE) and [NOTICE](NOTICE) for full attribution.

## What's included

- **Jetpack Compose** UI throughout, Material 3 (with Material 3 Expressive APIs)
- **Dynamic theming** (`lib/dynamic-theme`) — Material You dynamic color, custom color tuples,
  AMOLED mode, theme contrast levels, emoji-as-primary-color
- **Multi-module architecture**: `core/*` (data, domain, DI, resources, settings, ui, utils, crash),
  `lib/*` (dynamic-theme, gesture, modalsheet, zoomable, snowfall), `feature/*`
- **Dependency injection** via Dagger Hilt, wired through Gradle convention plugins in `build-logic/`
- **Navigation** via [Decompose](https://github.com/arkivanov/Decompose) — a serializable `Screen`
  sealed class and component-based navigation, predictive back included
- **DataStore-backed settings** with a searchable settings screen (`feature/settings`) as a
  worked example of the pattern
- **Modern app plumbing**: splash screen API, edge-to-edge, Coil image loading, in-app review /
  in-app update hooks, app shortcuts, crash handling screen, DataStore backup/restore, Detekt
  static analysis, GitHub Actions CI, Macrobenchmark module
- Four example feature modules illustrating the pattern: `main` (home/navigation host),
  `settings`, `media-picker` (Android Photo Picker), `help`, and `easter-egg` (minimal module)

## What was removed

All image-editing feature modules (crop, filters, resize, PDF tools, QR codes, OCR, background
removal, and ~45 others) and the image-processing libraries backing them (OpenCV, ONNX/neural
tools, cropper, document scanner, palette, curves, ascii-art, collages, qrose). The Gradle
`foss`/`market` product flavor split and Firebase Crashlytics/Analytics wiring were also removed
in favor of a single, simple build.

`core/data` still retains ImageToolbox's original multi-format image codec/compression backend
(AVIF, JXL, WebP, PDF rendering, etc.). It compiles and isn't reachable from the kept example
screens, but removing it wasn't necessary to reach a clean build — prune it if you don't need it.

## Getting started

1. Use this repository as a template (the GitHub "Use this template" button), or clone it directly.
2. Open in Android Studio (Kotlin/Compose-aware version) and let Gradle sync.
3. Update `applicationId` and `android.namespace` in [app/build.gradle.kts](app/build.gradle.kts)
   and rename the `com.t8rin.imagetoolbox` package throughout via your IDE's rename refactor
   (safer than a text find/replace, since it fixes imports and resource references together).
4. Add new feature modules following the pattern in `feature/settings` or `feature/help`:
   - Add a `Screen` subtype in
     [core/ui/.../navigation/Screen.kt](core/ui/src/main/kotlin/com/t8rin/imagetoolbox/core/ui/utils/navigation/Screen.kt)
   - Register it in `feature/root`'s `NavigationChild.kt` and `ChildProvider.kt`
   - Add the module dependency to `feature/root/build.gradle.kts` and `settings.gradle.kts`

## Building

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

Detekt is wired into the build-logic convention plugins (`./gradlew detekt`) but isn't run in CI —
the inherited vendor UI code has a large backlog of pre-existing style findings (magic numbers,
missing EOF newlines) that predate this template and weren't introduced by the strip-down.

## License

Apache License 2.0 — see [LICENSE](LICENSE) and [NOTICE](NOTICE).
