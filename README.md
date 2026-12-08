# Moto CQA Battery Quick Tile

A minimal Android Studio starter project for a Quick Settings tile that attempts to launch Motorola CQATest.

## Current build scope

- Adds a Quick Settings tile named **CQA Battery**.
- Tapping it attempts to launch the app with package name `com.motorola.motocit`.
- Does not run a persistent background service.
- Does not require root.

## Important device limitation

Motorola firmware differs by model, region and Android release. This starter project can only launch CQATest if that package is installed and exposes a launchable activity.

It does **not yet deep-link to the Battery test page**. That requires the exact exported activity/component or supported intent for the specific phone firmware. Android also does not let this tile force-close another app when the user presses Back; Back behaviour is controlled by CQATest itself.

## Build APK

1. Open this folder in Android Studio (recent version).
2. Allow Gradle sync and install Android SDK Platform 35 if prompted.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. APK output: `app/build/outputs/apk/debug/app-debug.apk`.

Requires JDK 17 for Android Gradle Plugin 8.7.3.

## Add the tile

1. Install the APK.
2. Pull down Quick Settings twice.
3. Tap Edit (pencil).
4. Find **CQA Battery** and drag it into active tiles.
5. Tap the tile.

If the tile does not appear, restart the phone and check that the app installed successfully.
