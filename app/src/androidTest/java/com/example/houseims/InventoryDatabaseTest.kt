package com.example.houseims

import androidx.room.Room
import androidx.test.platform.app.InstrumentationRegistry
import com.example.houseims.data.InventoryDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import java.util.UUID

class InventoryDatabaseTest {
    @Test
    fun inventorySurvivesReopenAndMutationsAffectOnlyTheSelectedEntry() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val filename = "inventory-test-${UUID.randomUUID()}.db"
        fun open() = Room.databaseBuilder(context, InventoryDatabase::class.java, filename).build()
        var db = open()
        try {
            val initial = db.inventory()
            assertTrue(initial.observeItems().first().isEmpty())
            initial.save(null, " Keys ", " Bowl ", 1)
            initial.save(null, "Keys", "Drawer", 2)
            val firstId = initial.observeItems().first().single { it.spot == "Bowl" }.locationId
            db.close()
            db = open()
            val reopened = db.inventory()
            val original = reopened.observeItems().first()
            assertEquals(2, original.size)
            assertEquals("Keys", original.single { it.locationId == firstId }.name)
            reopened.save(firstId, "Spare keys", "Hall shelf", 3)
            assertTrue(runCatching { reopened.save(firstId, "Spare keys", "Hall shelf", 0) }.isFailure)
            val moved = reopened.observeItems().first().single { it.locationId == firstId }
            assertEquals("Hall shelf", moved.spot)
            assertEquals(3, moved.quantity)
            assertEquals(1, reopened.remove(firstId))
            val remaining = reopened.observeItems().first().single()
            assertEquals("Drawer", remaining.spot)
            assertEquals(2, remaining.quantity)
        } finally {
            db.close()
            context.deleteDatabase(filename)
        }
    }
}
