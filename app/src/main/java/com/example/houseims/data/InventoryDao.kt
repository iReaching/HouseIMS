package com.example.houseims.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction as AtomicWrite
import kotlinx.coroutines.flow.Flow

internal data class StoredItem(val locationId: Long, val name: String, val spot: String, val quantity: Int)

@Dao
internal abstract class InventoryDao {
    @Query("""
        SELECT locations.id AS locationId, products.name, locationName AS spot, quantityAtLocation AS quantity
        FROM locations JOIN products ON products.id = locations.productId
        ORDER BY products.name COLLATE NOCASE, locationName COLLATE NOCASE, locations.id
    """)
    abstract fun observeItems(): Flow<List<StoredItem>>

    @Insert
    protected abstract suspend fun insertProduct(product: Product): Long

    @Insert
    protected abstract suspend fun insertLocation(location: Location): Long

    @Query("""UPDATE products SET name = :name, quantity = :quantity, lastUpdated = :now
              WHERE id = (SELECT productId FROM locations WHERE id = :locationId)""")
    protected abstract suspend fun updateProduct(locationId: Long, name: String, quantity: Int, now: Long): Int

    @Query("""UPDATE locations SET locationName = :spot, quantityAtLocation = :quantity, lastUpdated = :now
              WHERE id = :locationId""")
    protected abstract suspend fun updateLocation(locationId: Long, spot: String, quantity: Int, now: Long): Int

    @AtomicWrite
    open suspend fun save(locationId: Long?, name: String, spot: String, quantity: Int) {
        require(name.isNotBlank() && spot.isNotBlank() && quantity > 0)
        if (locationId == null) {
            val id = insertProduct(Product(name = name.trim(), quantity = quantity))
            insertLocation(Location(productId = id, locationName = spot.trim(), quantityAtLocation = quantity))
        } else {
            val now = System.currentTimeMillis()
            check(updateProduct(locationId, name.trim(), quantity, now) == 1)
            check(updateLocation(locationId, spot.trim(), quantity, now) == 1)
        }
    }

    // The location row is removed by the product foreign key's ON DELETE CASCADE.
    @Query("DELETE FROM products WHERE id = (SELECT productId FROM locations WHERE id = :locationId)")
    abstract suspend fun remove(locationId: Long): Int
}
