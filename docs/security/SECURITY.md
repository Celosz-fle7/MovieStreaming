# Security

- Tokens stored via `SecureTokenStorage` (EncryptedSharedPreferences with fallback).
- `AuthInterceptor` adds bearer token; `TokenAuthenticator` refreshes tokens.
- `RequestIdInterceptor` adds request IDs.
- No secrets or API keys are stored in source code.
- Release builds should enable minify and proper signing in CI secrets.
