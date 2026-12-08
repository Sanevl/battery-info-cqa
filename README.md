# Moto CQA Battery Quick Tile

This is a complete source repository intended to be uploaded to GitHub. It includes a GitHub Actions workflow that builds a debug APK and publishes it as an Actions artifact.

## Upload everything

1. Download and extract this ZIP on your computer.
2. Open your GitHub repository.
3. Choose **Add file → Upload files**.
4. Upload **all files and folders inside this extracted folder**, including the hidden `.github` folder.
5. Commit the upload to `main` or `master`.

Do not upload only the ZIP file. Upload its extracted contents.

## Build the APK

The workflow runs automatically after a push to `main` or `master`. You can also open **Actions → Build Moto CQA Battery APK → Run workflow**.

When the run completes:
1. Open the completed workflow run.
2. Scroll to **Artifacts**.
3. Download `Moto-CQA-Battery-debug-apk`.
4. Extract the artifact ZIP to get `app-debug.apk`.
5. Transfer and install the APK on your Motorola phone. You may need to allow installation from that source.

## Add the Quick Settings tile

1. Install and open the app once.
2. Pull down Quick Settings twice.
3. Tap Edit (usually a pencil icon).
4. Find **CQA Battery** and add it to active tiles.
5. Tap the tile.

## Device-specific limitation

This first version tries to launch the package `com.motorola.motocit`. Motorola package names, enabled components and CQA menu structure vary by model and firmware. This build does not yet guarantee opening the Battery sub-menu directly. It also cannot force another app to close when Back is pressed; that behaviour is controlled by the CQA app and Android.

Send the exact Motorola model and Android version to investigate the direct Battery-page launch path.
