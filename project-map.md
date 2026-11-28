# HouseIMS project map

HouseIMS records household items so family members can look up where to find them. Single-device offline Android app, module `:app`, package `com.example.houseims`, Kotlin, Jetpack Compose, Material 3. Use the source for the current task.

## UI

Paths below are relative to `app/src/main/java/com/example/houseims/`.

| File | Responsibility |
| --- | --- |
| `MainActivity.kt` | Hosts the theme and an activity-scoped `InventoryViewModel`. |
| `ui/inventory/InventoryHome.kt` | Keeps the search text, filters by item name or storage spot, and connects list and dialog callbacks. |
| `ui/inventory/InventoryViewModel.kt` | Collects Room rows, owns the active editor, guards writes, and closes the editor after a successful save or removal. |
| `ui/inventory/InventoryScreen.kt` | Renders rows keyed by `locationId`, search, add/edit actions, loading, retry, and empty states. |
| `ui/inventory/ItemDialog.kt` | Edits a name, spot, and positive whole quantity. Requires confirmation for removal. |
| `ui/theme/` | Material theme, colors, and typography. |

UI strings live in `app/src/main/res/values/strings.xml`.

## Inventory data

- `data/InventoryDatabase.kt` opens the on-device Room database `household.db`. Schema version 1 is recorded under `app/schemas/`.
- `data/InventoryDao.kt` defines the joined UI row `StoredItem`, observes an alphabetized list using a Flow, and adds or edits a product and its location in one transaction.
- Each inventory entry owns one `Product` and one `Location`. A unique indexed foreign key links the location to the product. Deleting that product also deletes its location. Duplicate names in different spots are independent entries.
- `Category.kt` and `Transaction.kt` are unused models outside the active database schema. There are no accounts or cross-device synchronization.

## Checks

Use the Gradle wrapper from the repository root. `:app:build` builds debug/release and runs lint and local unit tests. `:app:connectedDebugAndroidTest` runs device tests, including `InventoryDatabaseTest` and `InventoryUiTest`. SDK levels and Room dependencies are in `app/build.gradle.kts`. Plugin versions are in `gradle/libs.versions.toml`.
