# Moto CQA Battery Quick Tile

## GitHub upload
Extract this ZIP and upload all extracted files and folders to the root of your GitHub repository. Include the hidden `.github` folder and its `workflows/build-apk.yml` file.

## Build
The workflow runs automatically after a push to `main` or `master`, or manually from Actions → Build Moto CQA APK → Run workflow.

When successful, open the completed run and download the `Moto-CQA-Battery-debug-apk` artifact. Extract it to get `app-debug.apk`.

## Install and add tile
Install the APK, open it once, pull down Quick Settings twice, tap Edit, add **CQA Battery**, then tap the tile.

## Limitations
This version attempts to launch the package `com.motorola.motocit`. It does not guarantee direct navigation to the Battery sub-menu; that requires the exact exported component or supported intent on the specific Motorola firmware. Back/exit behaviour inside CQATest is controlled by CQATest and Android.
