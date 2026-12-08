# Crazy Alpaca AI — Android preview project

This is a buildable Android starter project, not a completed game solver.

## What this preview does
- Requests Android MediaProjection permission.
- Starts a foreground screen-capture service.
- Provides an Accessibility Service declaration that can perform gestures after the user enables it.
- Includes a GitHub Actions workflow that builds a debug APK.

## What it does NOT do yet
- It does not identify Crazy Alpaca tiles.
- It does not determine which tiles are covered or available.
- It does not calculate winning moves.
- It does not automatically tap the game.

Those parts need to be implemented and tested against live screenshots before automatic play is safe.

## Build the APK using only your Android phone
1. Create or sign in to a GitHub account.
2. Create a new public or private repository named `CrazyAlpacaAI`.
3. Upload the contents of this ZIP, keeping the folder structure.
4. Open the repository's **Actions** tab.
5. Select **Build Crazy Alpaca AI APK** and tap **Run workflow**.
6. When it finishes, open the run and download the `CrazyAlpacaAI-debug-apk` artifact.
7. Extract the downloaded ZIP and install `app-debug.apk`. Android may ask you to allow installs from that browser/file manager.

## Phone permissions
Screen capture is requested by Android when you tap START SCREEN CAPTURE. The accessibility service is separately enabled by the user in Android Settings. Keep it disabled unless you are testing a feature you understand.

## Requirements
Android 8.0+ (API 26+) for this starter. Build uses Android Gradle Plugin 8.7.3, Kotlin 2.0.21, Gradle 8.9 and JDK 17.
