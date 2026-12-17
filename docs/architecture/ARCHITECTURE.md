# StreamingVOD Architecture

- Kotlin + Jetpack Compose for Android Phone and Android TV.
- MVI + Clean Architecture per feature (presentation, domain, data, di).
- Shared core modules for network, database, datastore, media, security, and design system.
- Phone and TV have separate UI/navigation modules (`platform/phone`, `platform/tv`) but share all business logic.
- Rust native modules are isolated under `native/` and bridged via JNI (`native/android`).
- API contracts are placeholders in `api/` until the final contract is approved.

Build flow: Compose UI -> MVI ViewModel -> UseCase -> Repository -> Room/DataStore or Retrofit -> Mapper -> Domain Model -> UI State.
