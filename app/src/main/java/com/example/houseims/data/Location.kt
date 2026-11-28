package com.example.houseims.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(
    tableName = "locations",
    foreignKeys = [ForeignKey(entity = Product::class, parentColumns = ["id"], childColumns = ["productId"],
        onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["productId"], unique = true)]
)
data class Location(                                        // Represents a specific storage location for a product in the inventory
    @PrimaryKey(autoGenerate = true) val id: Long = 0,      // Unique identifier for the location
    val productId: Long,                                    // Link to Product table
    val locationName: String,                               // Name of the location where the product is stored (e.g., "Shelf A", "Cabinet")
    val quantityAtLocation: Int,                            // Number of items of the product at this specific location
    val lastUpdated: Long = System.currentTimeMillis()      // Timestamp of last update
) : Serializable {
    companion object {                                      // Companion object to hold default values or constants related to Location
        const val DEFAULT_LOCATION = "Main Storage"         // Default location name for products
    }
}
