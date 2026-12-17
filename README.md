# StreamingVOD

Streaming VOD platform for Android Phone and Android TV built with Kotlin, Jetpack Compose, MVI + Clean Architecture, Media3, Retrofit/OkHttp, Room, DataStore, and Rust via Cargo NDK + JNI.

## Structure

- `app/` - application entry, DI entry, manifest.
- `platform/phone`, `platform/tv`, `platform/shared` - device-specific UI and navigation.
- `core/` - shared foundation (common, designsystem, mvi, navigation, network, api-contract, database, datastore, security, media, image, analytics, logging, connectivity, permissions, downloads, background, localization, testing).
- `feature/` - 21 feature modules following presentation/domain/data/di.
- `native/` - Rust workspace (native-core, media-utils, telemetry-core, jni-bridge) + Android JNI bridge.
- `api/` - placeholder OpenAPI contracts, schemas, mock responses/fixtures.
- `docs/` - architecture, UI design, API contract, database, security, testing.
- `scripts/` - build-phone, build-tv, build-native, generate-api, update-version.

## Notes

- API contract is currently placeholder; final contract will be integrated after UI/features are approved.
- Phone and TV share domain, data, network, database, and playback layers.
- Update Center reads version info from `version.json`; use `scripts/update-version.sh <name> <code>` to bump version.

## CI

- `android-ci.yml`: uses `gradle/actions/setup-gradle` for automatic Gradle caching; skips runs for `docs/**` and `README.md` changes.
- `native-ci.yml`: uses `Swatinem/rust-cache` for Rust workspace caching; skips docs-only changes.
- `release.yml`: builds release APK on `v*` tags and publishes GitHub release.

## Build

```bash
./gradlew :app:assembleDebug
./gradlew testDebugUnitTest
cd native && cargo test --workspace
```
