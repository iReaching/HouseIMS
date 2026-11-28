package com.example.houseims.ui.inventory

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
internal fun InventoryHome(inventory: InventoryViewModel) {
    var query by rememberSaveable { mutableStateOf("") }
    val items = inventory.items
    val filteredItems = remember(items, query) {
        val term = query.trim()
        items.orEmpty().filter { it.name.contains(term, ignoreCase = true) || it.spot.contains(term, ignoreCase = true) }
    }
    InventoryScreen(
        query = query,
        onQueryChange = { query = it },
        items = filteredItems,
        loading = items == null && !inventory.readFailed,
        readFailed = inventory.readFailed,
        onRetry = inventory::load,
        onAddItem = { inventory.openEditor(null) },
        onEditItem = inventory::openEditor
    )

    inventory.editor?.let { editor ->
        ItemDialog(
            original = editor.original,
            saving = inventory.saving,
            writeFailed = inventory.writeFailed,
            onDismiss = inventory::dismissEditor,
            onSave = inventory::save,
            onRemove = inventory::remove
        )
    }
}
