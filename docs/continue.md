# Using Continue with HouseIMS

Use this guide when working with your local model in VS Code. Give the model the [project map](../project-map.md) for a compact overview of the current code.

## Start a task in Continue

1. Open the HouseIMS folder in VS Code and start a fresh **Continue Chat**. Select your local AI model.
2. Type `@Files` in the chat box and choose `project-map.md`. Use the same picker to attach the one source file that owns the behavior you want to change. For a small question, you can highlight just the relevant function and press `Ctrl+L`.
3. Describe one outcome and how you will check it. If you want to write the code yourself, ask for one hint at a time. If your AI needs a caller or a type definition, attach that specific file next.

For follow-ups in the same conversation, refer to the map you already attached. When switching to a new task, start a fresh chat and attach the map again. Leave this guide, whole folders, and build output out of routine prompts. For a build error, paste the first relevant error with its file and line. [Continue’s context selection guide](https://docs.continue.dev/ide-extensions/chat/context-selection)

## Try it with item search

Attach the map and [InventoryHome.kt](../app/src/main/java/com/example/houseims/ui/inventory/InventoryHome.kt), and try this prompt.

> Search already finds items by name. Help me extend the existing filter to match a storage spot too. Explain one small edit and let me write it. I’ll check that “KEYS” and “blue bowl” both find Spare keys and that clearing the search restores the whole list.

To work on how results appear, attach [InventoryScreen.kt](../app/src/main/java/com/example/houseims/ui/inventory/InventoryScreen.kt). It already shows “No items found” when a nonblank search returns zero rows.

## When you tackle storage

- **Read saved locations.** Attach [Location.kt](../app/src/main/java/com/example/houseims/data/Location.kt) and [Product.kt](../app/src/main/java/com/example/houseims/data/Product.kt). Ask for guidance on a Room query joining `locations.productId` to `products.id`. Check that an item stored in two spots produces two rows, each with its own quantity.
- **Save an item.** Attach [AddItemDialog.kt](../app/src/main/java/com/example/houseims/ui/inventory/AddItemDialog.kt) and `InventoryHome.kt`. The dialog already sends the name and spot to a callback that adds a row in memory. Ask how to collect the remaining product fields and save the product and its location in one database transaction. A successful save should survive an app restart. A failed save should keep the draft.

## Keep the map accurate

After you verify a feature, update the affected row in the project map. For example, once “blue bowl” finds Spare keys, update the search entry to say it matches both names and storage spots. Keep exercise prompts in this guide.
