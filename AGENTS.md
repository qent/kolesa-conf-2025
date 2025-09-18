# Kotlin Android Development Guidelines

## Architecture & Code Quality
- Prefer a clear separation of concerns using patterns such as MVVM or MVI; keep UI, domain, and data layers decoupled.
- Embrace unidirectional data flow and state holders (e.g., `ViewModel`, `StateFlow`) to simplify reasoning about UI state.
- Use dependency injection (Hilt or Koin) to manage object graphs, improve testability, and avoid service locators.
- Keep business logic out of Activities/Fragments/Composables; move it into use-cases/interactors.
- Make data layer boundaries explicit with repository interfaces, DTOs, and mappers to isolate external APIs.
- Strive for small, cohesive classes and functions with single responsibilities; favor composition over inheritance.

## Kotlin Language Practices
- Enable `explicitApi` for libraries and use Kotlin contracts sparingly to document intent.
- Prefer immutable data structures (`val`, data classes) and Kotlin collections extensions for expressive code.
- Use coroutines with structured concurrency (`viewModelScope`, `lifecycleScope`) and dispatchers injected for tests.
- Avoid blocking calls on the main thread; leverage `suspend` functions or `Flow` for async work.
- Keep nullability explicit; leverage `sealed class` or `Result`-like wrappers for error handling.

## UI Layer
- Adopt Jetpack Compose for new UI while keeping Views consistent via `Composable` previews and UI tooling.
- For legacy Views, use databinding/viewbinding (avoid `findViewById`) and encapsulate UI logic in custom views.
- Keep UI state in `ViewModel` (or presenter) and feed it to the UI via immutable models.
- Support multiple screen sizes and orientations; use `Modifier.padding(WindowInsets.safeDrawing)` or `ConstraintLayout`.
- Follow Material Design 3 components, theming, and accessibility requirements (contrast, content descriptions).

## Testing Strategy
- Cover business logic with unit tests (`JUnit`, `kotest`), concurrency with coroutine test APIs (`runTest`).
- Write instrumentation tests for integration paths (e.g., Room, navigation) and UI tests (Compose testing or UIAutomator).
- Use fake or mock implementations for data sources; avoid hitting real backends in tests.
- Automate regression suites with CI pipelines; collect artifacts (screenshots, videos) for flaky test analysis.
- Monitor flakiness and stabilize tests via idling resources, synchronization utilities, or retry analyzers when justified.

## Build & Tooling
- Keep Gradle scripts in Kotlin DSL, use version catalogs/TOML for dependency management, and enable configuration cache.
- Enforce static analysis (Ktlint/Detekt, Android Lint) and treat warnings as build failures when feasible.
- Use modularization to isolate features, reduce build times, and enable dynamic delivery where it makes sense.
- Configure ProGuard/R8 for release builds, shrink resources, and sign artifacts securely.
- Automate code formatting, dependency updates (e.g., Renovate), and changelog generation.

## Performance & Reliability
- Profile startup and runtime behavior with `Macrobenchmark`, `Baseline Profiles`, and `Android Studio Profiler`.
- Cache expensive operations, use Room/Datastore for persistence, and avoid unnecessary `LiveData` transformations.
- Optimize network with pagination, response caching, and efficient serialization (Kotlinx or Moshi).
- Adopt Crashlytics/Sentry and structured logging; wire health dashboards/alerts and regularly triage issues.
- Implement feature flags/remote configs for safe rollouts and rapid mitigations.

## Security & Privacy
- Store secrets in Android Keystore or remote config; never hardcode credentials or API keys.
- Use HTTPS with certificate pinning where appropriate and validate backend responses.
- Follow least-privilege permissions; justify each permission with in-app education and runtime rationale.
- Sanitize user-generated content and protect against intent injection; verify deep link inputs.
- Comply with data regulations (GDPR/CCPA); provide data export/delete flows and logging policies.
