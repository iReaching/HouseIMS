# HouseIMS

HouseIMS is an open-source Android app for remembering where the family put things. Record **Spare keys** in **Entryway · Blue bowl**, for example, and search for either `keys` or `bowl` to find them.

## What works today

- Tap **Add item** to record a name, storage spot, and quantity. The quantity starts at one.
- Search by any part of an item name or storage spot, ignoring case. Clear the search to browse the inventory alphabetically.
- Tap an entry to rename it, move it, or adjust its quantity. Use **Remove item** in the editor to delete it after confirmation.

The inventory starts empty and is saved on this device with Room. It works offline and survives app restarts. Record separate entries when the same item is kept in two places. Each device maintains its own inventory.

## Run the app

1. Clone the repository and open its root folder in Android Studio.
2. Install Android SDK Platform 37 through the SDK Manager and let Gradle sync.
3. Select the `app` run configuration, choose an emulator or device running Android 7.0 (API 24) or newer, and click **Run**.

To build the debug APK and run local unit tests from the repository root on Windows, run the wrapper command below.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
```

On macOS or Linux, run `sh gradlew :app:assembleDebug :app:testDebugUnitTest`.

With an Android emulator running, use `.\gradlew.bat :app:connectedDebugAndroidTest` to exercise database persistence and the add, search, edit, and remove flow.

## Release an APK

Pushing a version tag such as `v1.0` runs GitHub Actions and attaches a signed APK to a draft release. See the [release guide](docs/releases.md) for signing-key setup, the tag commands, and the manual upload option.

## Source layout

The app uses Kotlin and Jetpack Compose with Material 3. Kotlin source lives under `app/src/main/java/com/example/houseims/`.

```text
MainActivity.kt                App entry point
data/
    InventoryDatabase.kt       Local Room database
    InventoryDao.kt            Inventory queries and atomic writes
    Product.kt, Location.kt    Item records and storage spots
ui/
    inventory/
        InventoryHome.kt       Search and dialog wiring
        InventoryViewModel.kt  Observes inventory and handles writes
        InventoryScreen.kt     Search field and item list
        ItemDialog.kt          Add, edit, and remove controls
    theme/
        Color.kt               Palette
        Theme.kt               Light and dark themes
        Type.kt                Typography
```

For file responsibilities and current behavior, see the [project map](project-map.md). For local-model prompts and context selection in VS Code, see [Using Continue with HouseIMS](docs/continue.md).

## License

HouseIMS is licensed under the [Apache License 2.0](LICENSE).
