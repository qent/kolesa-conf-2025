# UI Test Harness for External APKs

This project hosts instrumentation tests written in Kotlin that exercise an Android application distributed only as APK splits (without access to its source). Tests rely on UIAutomator for device interaction and use Espresso matchers for assertions.

## Project Layout
- `ui-test/` – Android application module that packages instrumentation tests.
- `app_extracted/` – Directory containing the APK splits to install on the test device (`adb install-multiple` friendly).
- `AGENTS.md` – Kotlin/Android best-practices reference.
- `Makefile` – Helper targets that export the required environment variables before invoking Gradle.

## Prerequisites
1. **Java 17 runtime** – install via Homebrew:
   ```bash
   brew install openjdk@17
   ```
2. **Android SDK + platform tools** – ensure `adb` is accessible and a device/emulator is available.
3. **Gradle wrapper** – included in the repo; no extra installation is needed.

## Environment Variables
The Makefile exports sensible defaults:
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home`
- `ANDROID_SDK_ROOT=$HOME/Library/Android/sdk`
- `GRADLE_USER_HOME=$PWD/.gradle-home`
- `PATH` prepended with `$JAVA_HOME/bin`

If your environment differs, override them when invoking `make`, for example:
```bash
make JAVA_HOME="/path/to/jdk" ANDROID_SDK_ROOT="/path/to/sdk" assemble
```

To inspect the values that will be used:
```bash
make env
```

## Installing the Target APK
Place all split APK files for the target app inside `app_extracted/`. The build script defines a Gradle task (`installTargetApp`) that installs every file in that folder with `adb install-multiple`. Trigger it either via Make or Gradle directly:
```bash
make install-target
# or
JAVA_HOME=... ./gradlew :ui-test:installTargetApp
```

## Building & Running Tests
### Assemble the instrumentation APK
```bash
make assemble
```
This generates `ui-test-debug-androidTest.apk` inside `ui-test/build/outputs/apk/androidTest/debug`.

### Run tests on a connected device/emulator
1. Ensure the device is visible via `adb devices` and the target application is not already running in the foreground.
2. Execute:
   ```bash
   make connected
   ```
   This depends on the APK installation task, launches the app under test using `LaunchMainActivityRule`, and runs the UIAutomator-based smoke test that asserts a view containing the substring `"kolesa"` is present.

### Alternative: direct Gradle invocation
If you prefer not to use Make, export the variables and run Gradle manually:
```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
export ANDROID_SDK_ROOT=$HOME/Library/Android/sdk
export GRADLE_USER_HOME=$PWD/.gradle-home
export PATH="$JAVA_HOME/bin:$PATH"

./gradlew :ui-test:assembleAndroidTest
./gradlew :ui-test:connectedDebugAndroidTest
```

## Troubleshooting
- **`SDK location not found`** – verify `ANDROID_SDK_ROOT` (or `sdk.dir` in `local.properties`) is correct.
- **`UnknownHostException` while downloading Gradle distribution** – ensure network access to `services.gradle.org` or copy an existing distribution into `.gradle-home/wrapper/dists`.
- **Target app missing elements** – confirm the device language/locale matches expectations and the APK splits in `app_extracted/` belong to the same version.

## Additional Notes
- Tests rely on UIAutomator for interaction; Espresso is only used for matchers.
- `LaunchMainActivityRule` wakes the device, returns to the launcher, launches the target package (`kz.kolesa` by default), and tears down by pressing Home.
- Adjust timeouts or target package name via `LaunchMainActivityRule` constructor if you need to exercise a different application.
