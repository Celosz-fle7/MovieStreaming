# Testing Strategy

- Unit tests per core/feature module (`src/test`).
- MVI reducer tests for state transitions.
- Repository tests for cache/API behavior.
- UI/navigation tests (`src/androidTest`).
- TV focus tests for D-pad navigation.
- Native tests via `cargo test --workspace` in `native/`.
