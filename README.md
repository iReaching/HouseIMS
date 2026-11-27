# HouseIMS

HouseIMS is an open-source Android app for remembering where the family put things. Search for `keys`, for example, and the sample inventory shows **Spare keys — Entryway · Blue bowl**.

## What works today

- Browse four sample items, each with a storage spot and a quantity.
- Search item names as you type, ignoring case. Clear the search to see every item again.
- Add an item by entering its name and storage spot. New items start with a quantity of one.

**Added items last for the current session.** A fresh launch starts with the four samples again. The project includes Room entities for inventory data, but database storage is still to be implemented.

## Run the app

1. Clone the repository and open its root folder in Android Studio.
2. Install Android SDK Platform 37 through the SDK Manager and let Gradle sync.
3. Select the `app` run configuration, choose an emulator or device running Android 7.0 (API 24) or newer, and click **Run**.

To build the debug APK and run local unit tests from the repository root on Windows, run the wrapper command below.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
```

On macOS or Linux, run `sh gradlew :app:assembleDebug :app:testDebugUnitTest`.

## Source layout

The app uses Kotlin and Jetpack Compose with Material 3. Kotlin source lives under `app/src/main/java/com/example/houseims/`.

```text
MainActivity.kt                App entry point
data/
    Product.kt                 Household items
    Location.kt                Where an item is stored and how many are there
    Category.kt                Item categories
    Transaction.kt             Incoming and outgoing stock
ui/
    inventory/
        InventoryHome.kt       Screen state and sample items
        InventoryScreen.kt     Search field and item list
        AddItemDialog.kt       Add-item form
    theme/
        Color.kt               Palette
        Theme.kt               Light and dark themes
        Type.kt                Typography
```

For file responsibilities and current behavior, see the [project map](project-map.md). For local-model prompts and context selection in VS Code, see [Using Continue with HouseIMS](docs/continue.md).

## License

HouseIMS is licensed under the [Apache License 2.0](LICENSE).
