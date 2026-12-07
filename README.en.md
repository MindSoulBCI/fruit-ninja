# SpatialFruit (水果忍者)

A native fruit-slicing game for PICO, built with Kotlin, Jetpack Compose and PICO Spatial SDK 6.1.9 (SpatialUI + PicoTheme). The APK is a native Stage app; it does not use a WebView.

## What is implemented

- 3D fruit with baked textures that launch in waves, plus cut halves, pulp particles, a slice trail and sound effects.
- Three modes: Classic (3 misses or a bomb ends the round), Arcade (60 s, bombs cost 10 points, Frenzy every 20 slices) and Zen (90 s, no bombs).
- Combo bonus for 3+ consecutive slices, score / lives / timer panel, settings panel with mode select, pause, restart and sound toggle.
- Slicing by tapping or dragging across fruit with a pointer, and by sweeping tracked index fingertips through fruit.
- Optional mindsoul.cn account sign-in / sign-up window (guest play works without an account).
- Chinese and English UI.

## Honest status

Pointer tapping was verified in the PICO emulator. Hand-tracking slicing is implemented but **has not been validated on a real headset**; drag-slicing and two-hand tracking still need on-device testing. Persistent high scores are not implemented.

## Requirements

- JDK 21
- Android SDK and the bundled Gradle wrapper
- A PICO device or the PICO emulator (`pico-cli`) for running

## Build

```sh
JAVA_HOME=/path/to/jdk-21 ./gradlew assembleDebug testDebugUnitTest
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Language

By default the UI follows the system language: Chinese on Chinese systems, English otherwise. You can override this in the in-game **Dojo Settings** panel under **Language** (System / 中文 / English). The choice takes effect immediately and is remembered across launches.

The web version in `src/` and the root `index.html` is a separate HTML5 game and is not part of the APK.
