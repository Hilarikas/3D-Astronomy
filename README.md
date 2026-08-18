# Solar System Explorer — Real-Time 3D Astronomy (Android)

A professional mobile planetarium and scientific Solar System simulator for Android.
Planetary positions are **computed live** from JPL Keplerian orbital elements for any
selected date/time — never a looping animation.

![status](https://img.shields.io/badge/platform-Android-blue) ![kotlin](https://img.shields.io/badge/Kotlin-1.9-orange) ![compose](https://img.shields.io/badge/UI-Jetpack%20Compose-green)

---

## What this build contains

This is a **buildable Android Studio project** implementing the scientific and
rendering core of the full specification. It is architected exactly as the spec
requires — four independent layers — so the remaining feature modules bolt on
cleanly.

### ✅ Implemented

| Area | Detail |
|------|--------|
| **Astronomy engine** | Kepler orbital mechanics (Standish JPL element set, ~1800–2050). Heliocentric & geocentric ecliptic coordinates, RA/Dec, ecliptic lon/lat, distances, vis-viva orbital velocity, light-travel time, Newton–Raphson Kepler solver. |
| **Moon engine** | Low-precision lunar theory: phase, illumination %, age, distance, angular diameter. |
| **3D renderer** | OpenGL ES 2.0. Sun + 8 planets + Pluto, lit from the Sun, orbit rings sampled from each body's true ellipse, orbiting camera (rotate / pinch-zoom / two-finger pan / tap-pick / double-tap focus). |
| **Time simulation** | Play / pause / reverse / step / reset-to-now, 7 speed presets, arbitrary date/time. Astronomical clock is decoupled from the graphics frame rate. |
| **Scale modes** | Planet size: Realistic / Enhanced / Educational. Distance: Realistic / Compressed / Compact — with clear "visual scaling" warnings. |
| **UI (Jetpack Compose)** | Six-tab navigation, deep-space glass UI, live info overlay, per-planet scientific dashboard, sky map (Canvas star chart + constellations), physics calculator, light-time table, settings. |
| **Offline** | All core features work with no network. Data is labelled CALCULATED vs STATIC. |
| **Accuracy honesty** | "● EPHEMERIS ACTIVE" indicator; simplified models are labelled as such. |

### 🔜 Designed-for, not yet built (extension points exist)
AR sky mode, device-sensor live sky, ISS/satellite tracking, eclipse/conjunction
event engine, high-precision (VSOP87/DE) ephemeris swap-in, planet surface textures,
guided tour, space-missions module, comparison charts.

---

## Architecture

```
com.astronomy.solarsystem
├── astronomy/     ← Astronomy Engine  (time, Kepler, coordinates, Moon)   — pure Kotlin, testable
├── data/          ← Data Layer        (planet DB, star catalog, constellations)
├── render/        ← Rendering Engine  (OpenGL ES, camera, geometry, scene state)
└── ui/            ← UI Layer          (Compose screens, ViewModel, theme)
```

The renderer knows nothing about Compose; the UI never computes positions; the
astronomy module has no Android dependencies. `SceneState` is the single shared
bridge between the UI (writer) and the GL thread (reader).

---

## Build & run

Requirements: **Android Studio Ladybug (or newer)**, JDK 17, Android SDK 34.

1. `File ▸ Open` this folder in Android Studio.
2. Let Gradle sync (it will generate the Gradle wrapper and `local.properties`).
3. Run on a device/emulator with **OpenGL ES 2.0** (any modern phone).

> **Note:** the binary `gradle/wrapper/gradle-wrapper.jar` is intentionally omitted.
> Android Studio supplies Gradle automatically. To build from the command line,
> first run `gradle wrapper` once (with a local Gradle install) to generate it.

- `minSdk` 24 · `targetSdk` 34 · `compileSdk` 34
- Kotlin 1.9.24 · AGP 8.5.2 · Compose BOM 2024.06

---

## Scientific notes

- Positions use the **Standish approximate Keplerian element set** — accurate to
  roughly arc-minutes for the planets across 1800–2050 AD. For higher precision,
  replace the element source in `astronomy/OrbitalElements.kt` with a VSOP87 or
  JPL DE series; the rest of the engine and UI need no changes.
- The Moon model is degree-level accurate — suitable for phases and visualization,
  not for occultation or eclipse timing.
- Values shown in the app are explicitly labelled **CALCULATED** (derived live) or
  **STATIC** (measured NASA fact-sheet constants).

Distances, masses and physical constants are from NASA planetary fact sheets.
