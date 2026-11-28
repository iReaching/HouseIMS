# Using Continue with HouseIMS

Use this guide when working with your local model in VS Code. Give the model the [project map](../project-map.md) for a compact overview of the current code.

## Start a task in Continue

1. Open the HouseIMS folder in VS Code and start a fresh **Continue Chat**. Select your local AI model.
2. Type `@Files` in the chat box and choose `project-map.md`. Use the same picker to attach the one source file that owns the behavior you want to change. For a small question, you can highlight just the relevant function and press `Ctrl+L`.
3. Describe one outcome and how you will check it. If you want to write the code yourself, ask for one hint at a time. If your AI needs a caller or a type definition, attach that specific file next.

For follow-ups in the same conversation, refer to the map you already attached. When switching to a new task, start a fresh chat and attach the map again. Leave this guide, whole folders, and build output out of routine prompts. For a build error, paste the first relevant error with its file and line. [Continue’s context selection guide](https://docs.continue.dev/ide-extensions/chat/context-selection)

## Trace an existing feature

Attach the map and [InventoryHome.kt](../app/src/main/java/com/example/houseims/ui/inventory/InventoryHome.kt). A useful first question is “Why does typing either keys or bowl find my Spare keys entry?” To study the layout, attach [InventoryScreen.kt](../app/src/main/java/com/example/houseims/ui/inventory/InventoryScreen.kt).

For persistence, start with [InventoryDao.kt](../app/src/main/java/com/example/houseims/data/InventoryDao.kt). Ask how a product and location are saved together, then read [InventoryDatabaseTest.kt](../app/src/androidTest/java/com/example/houseims/InventoryDatabaseTest.kt) to see how reopening the database is checked.

## Keep the map accurate

After verifying a change, update the affected entry in the project map. Keep learning prompts in this guide.
