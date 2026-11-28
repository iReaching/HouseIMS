package com.example.houseims

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
import java.util.UUID

class InventoryUiTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    private fun text(value: String) = ui.onNodeWithText(value)
    private fun awaitText(value: String) = ui.waitUntil(10_000) {
        ui.onAllNodesWithText(value).fetchSemanticsNodes().isNotEmpty()
    }

    @Test
    fun addFindMoveAndRemoveItem() {
        val item = "Test torch ${UUID.randomUUID().toString().take(8)}"
        val place = "Shelf ${UUID.randomUUID().toString().take(8)}"
        val moved = "$place upper"
        val search = hasSetTextAction() and hasText("Search items or places")

        // Filter to our unique entry so the test can coexist with a populated inventory.
        ui.onNode(search).performTextInput(item)
        awaitText("No items found")
        text("Add item").performClick()
        text("Save item").assertIsNotEnabled()
        text("Item name").performTextInput(item)
        text("Storage spot").performTextInput(place)
        text("Quantity").performTextReplacement("0")
        text("Save item").assertIsNotEnabled()
        text("Quantity").performTextReplacement("2")
        text("Save item").performClick()
        awaitText(place)
        ui.onNode(search).performTextReplacement(place.uppercase())
        text(item).assertExists().performClick()
        text("Storage spot").performTextReplacement(moved)
        text("Save item").performClick()
        awaitText(moved)
        text(item).performClick()
        text("Remove item").performClick()
        text("Cancel").performClick()
        text("Edit item").assertExists()
        text("Remove item").performClick()
        text("Remove").performClick()
        awaitText("No items found")
    }
}
