# AGENTS.md

This file provides guidance to AI agents working in this repository.

## Project Overview

**Yeyegram** — a Kotlin Multiplatform app using Compose Multiplatform, targeting Android and iOS.
Minimal scaffolding from JetBrains template.

## Architecture

Three modules:

- **`androidApp/`** — Android app entry point. `MainActivity` hosts the shared UI.
- **`shared/`** — Shared Compose UI and business logic, compiled to `commonMain` (shared code),
  `androidMain`, and `iosMain` (platform bindings).
- **`iosApp/`** — iOS app entry point. `MainViewController()` in `shared/src/iosMain/` bridges into
  SwiftUI.

The shared module uses `expect`/`actual` for platform-specific code (`Platform` interface with
`getPlatform()`).

## Key Files

- `shared/src/commonMain/kotlin/dev/lyrjie/yeyegram/App.kt` — Main composable entry point
- `shared/src/commonMain/kotlin/dev/lyrjie/yeyegram/Greeting.kt` — Sample platform-aware greeting
- `shared/src/commonMain/kotlin/dev/lyrjie/yeyegram/Platform.kt` — `expect fun getPlatform()`
- `shared/src/androidMain/kotlin/dev/lyrjie/yeyegram/Platform.android.kt` — Android `actual`
- `shared/src/iosMain/kotlin/dev/lyrjie/yeyegram/Platform.ios.kt` — iOS `actual`
- `androidApp/src/main/kotlin/dev/lyrjie/yeyegram/MainActivity.kt` — Android activity
- `shared/src/iosMain/kotlin/dev/lyrjie/yeyegram/MainViewController.kt` — iOS bridge
- `gradle/libs.versions.toml` — Version catalog (Kotlin 2.4.0, Compose Multiplatform 1.11.1, AGP
  9.0.1)

## Build & Run Commands

```bash
./gradlew :androidApp:assembleDebug        # Build Android debug APK
./gradlew :androidApp:assembleRelease      # Build Android release APK
./gradlew :shared:iosSimulatorArm64Test    # Run iOS simulator tests
./gradlew :shared:testAndroidHostTest      # Run Android host tests
```

Run configurations are available in the IDE (toolbar run widget).

## Agent Rules

- Use `rg` (ripgrep) over `grep` for searching — it's installed and faster.

## Tech Stack

- Kotlin 2.4.0
- Compose Multiplatform 1.11.1
- Android minSdk 24, compileSdk/targetSdk 36
- Jetpack Compose Material 3 (alpha, 1.11.0-alpha07)
