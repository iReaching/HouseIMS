package com.example.houseims.ui.inventory

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.houseims.ui.theme.HouseIMSTheme

// One row represents an item at one storage spot. Its ID belongs to the location row.
internal data class StoredItem(val locationId: Long, val name: String, val spot: String, val quantity: Int)


@Composable
internal fun InventoryHome() {
    val sampleItems = remember { mutableStateListOf(
        StoredItem(1, "Spare keys", "Entryway · Blue bowl", 1),
        StoredItem(2, "Measuring tape", "Garage · Top drawer", 1),
        StoredItem(3, "Spare batteries", "Kitchen · Utility drawer", 6),
        StoredItem(4, "Holiday lights", "Closet · Upper shelf", 2)
    ) }
    var query by rememberSaveable { mutableStateOf("") }
    var addingItem by rememberSaveable { mutableStateOf(false) }
    val filteredItems = sampleItems.filter { it.name.contains(query, ignoreCase = true)  }
    // First exercise: derive visible items from query and pass them to the screen.
    InventoryScreen(
        query = query,
        onQueryChange = { query = it },
        items = filteredItems,
        onAddItem = { addingItem = true },
    )
    if (addingItem) {
        AddItemDialog(
            onDismiss = { addingItem = false },
            onSave = { name, spot ->
                val newId = (sampleItems.maxOfOrNull { it.locationId } ?: 0) + 1
                sampleItems.add(StoredItem(
                    locationId = newId,
                    name = name.trim(),
                    spot = spot.trim(),
                    quantity = 1
                ))
                
                addingItem = false
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun InventoryPreview() {
    HouseIMSTheme { InventoryHome() }
}
