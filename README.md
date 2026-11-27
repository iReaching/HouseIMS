# HouseIMS

HouseIMS is an open-source Android household inventory app built around the question *Where did we put it?* Use this guide when working with your local AI model in Continue. The [project map](project-map.md) is the short reference to give the model.

## Kotlin source tree

Inside `app/src/main/java/com/example/houseims/`:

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

## Start a task in Continue

1. Open the HouseIMS folder in VS Code and start a fresh **Continue Chat**. Select your local AI model.
2. Type `@Files` in the chat box and choose `project-map.md`. Use the same picker to attach the one source file that owns the behavior you want to change. For a small question, you can highlight just the relevant function and press `Ctrl+L`.
3. Describe one outcome and how you will check it. If you want to write the code yourself, ask for one hint at a time. If your AI needs a caller or a type definition, attach that specific file next.

For follow-ups in the same conversation, refer to the map you already attached. When switching to a new task, start a fresh chat and attach the map again. Leave this README, whole folders, and build output out of routine prompts. For a build error, paste the first relevant error with its file and line. [Continue’s context selection guide](https://docs.continue.dev/ide-extensions/chat/context-selection)

## Try it with item search

Attach the map and [InventoryHome.kt](app/src/main/java/com/example/houseims/ui/inventory/InventoryHome.kt), then send the following prompt.

> I want to find an item by its name or storage spot. Using the attached file, point me to where the list is passed to the screen. Give me one hint and let me write the filter. I’ll check that “KEYS” and “blue bowl” both find Spare keys and that clearing the field restores every row.

Once the filter works, attach [InventoryScreen.kt](app/src/main/java/com/example/houseims/ui/inventory/InventoryScreen.kt) for the empty-result message. Test a search that matches nothing.

## When you tackle storage

- **Read saved locations.** Attach [Location.kt](app/src/main/java/com/example/houseims/data/Location.kt) and [Product.kt](app/src/main/java/com/example/houseims/data/Product.kt). Ask AI to guide you through a Room query joining `locations.productId` to `products.id`. Check that one item stored in two spots produces two rows, each with its own quantity. Then connect the rows to the screen through a ViewModel.
- **Save an item.** Begin with [AddItemDialog.kt](app/src/main/java/com/example/houseims/ui/inventory/AddItemDialog.kt). Decide how the form will supply the fields required by `Product`. When the database write is ready, wire the form’s `onSave` callback in `InventoryHome`. Insert the product and its location together using the generated product ID. Check that a failed save keeps the draft and a successful save survives an app restart.

## Keep the map accurate

After a feature works, update the affected row in the map to describe the behavior you verified. For example, once search passes your checks, replace the statement that every query displays all sample rows. Keep planned features and practice prompts here so AI can rely on the map as a description of the current code.
