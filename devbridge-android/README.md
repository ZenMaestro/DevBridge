# DevBridge Android (Jetpack Compose)

This is a minimal Android Studio project scaffold for the DevBridge mobile UI implemented with Kotlin and Jetpack Compose (Material3). It includes core screens inspired by the provided designs: Splash, Register, Login, Home, Upload, Details.

Run instructions
1. Open Android Studio and choose `Open` -> select the `devbridge-android` folder.
2. Let Gradle sync and index the project (install the Android Gradle plugin and Kotlin version if prompted).
3. Run the `app` module on an emulator or device.

CLI build with Gradle wrapper bootstrap (Windows)
1. Open PowerShell in `devbridge-android`.
2. Run: `./gradlew.bat assembleDebug`
3. Output APK path: `app/build/outputs/apk/debug/app-debug.apk`

CLI build with Gradle wrapper bootstrap (macOS/Linux)
1. Open terminal in `devbridge-android`.
2. Run: `chmod +x gradlew && ./gradlew assembleDebug`
3. Output APK path: `app/build/outputs/apk/debug/app-debug.apk`

What was added
- `gradlew.bat` and `gradlew` bootstrap scripts that download and run Gradle 8.6 when not installed globally.
- `gradle/wrapper/gradle-wrapper.properties` configured to Gradle 8.6 distribution.

Notes
- This is a minimal scaffold to get you started. Replace placeholders and add assets as needed.
- First CLI build requires internet access to download Gradle distribution zip.
