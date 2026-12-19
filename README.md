# Jungle Sentinel

An Android companion for MLBB jungle training, draft planning, and post-match review.

> **Scope and safety:** This project is a manual journaling and training starter. It does not read MLBB memory, inspect or capture gameplay, automate input, or provide live-match tactical assistance. Do not use third-party overlays or data collection in ways that violate game terms or platform policies.

## Current status

The initial Android app is intentionally small: it stores user-entered draft and post-match notes locally on the device. It is not an in-game overlay, AI coach, or source of current patch recommendations.

## Build

1. Install Android Studio with Android SDK Platform 35 and JDK 17.
2. Open this repository as a Gradle project and allow Android Studio to sync.
3. Run the `app` configuration on an Android device or emulator (minimum API 26).

The repository currently has no Gradle wrapper. Use Android Studio's Gradle integration or install a compatible Gradle distribution before invoking Gradle from a terminal.

## Project docs

- [Architecture and scope](docs/ARCHITECTURE.md)
- [Development roadmap](docs/ROADMAP.md)
- [Data source policy](docs/DATA_SOURCES.md)

## Contributions

Keep features offline-first and user-controlled. Proposed data sources must be legally usable, attributed, and versioned. Features that inspect the game process, extract live game state, automate play, or provide live-match advantage are out of scope.
