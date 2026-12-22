# Beanie Patcher Android project

This Android Studio project wraps the existing Beanie Patcher standalone HTML demo in a local Android WebView.

## Build an APK
1. Open this folder in Android Studio.
2. Let Gradle sync. If prompted, install the Android SDK Platform 35 and a compatible JDK (17).
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. For a shareable release, use **Build > Generate Signed Bundle / APK** and create a signing key.
5. The debug APK is normally at `app/build/outputs/apk/debug/app-debug.apk`.

## What this app does
- Displays the Beanie Patcher demo locally, without needing a network connection.
- Does not install Gorilla Tag mods, patch game files, inject code, or bypass game protections.
- The buttons in the HTML are demo/status controls only.

## Quest note
This project is an Android app wrapper, not a guarantee of Quest compatibility. Test on a supported Android device first. Installing an APK on Quest may require a supported sideloading workflow and the app must be signed. The Android project itself does not provide a Quest game-mod integration.
