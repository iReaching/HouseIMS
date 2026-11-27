package com.example.houseims.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "products")
data class Product(                                     // Represents a product in the inventory
    @PrimaryKey(autoGenerate = true) val id: Long = 0,  // Unique identifier for the product
    val name: String,                                   // Product name
    val sku: String,                                    // Barcode/SKU number
    val categoryId: Int,                                // Link to Category table
    val quantity: Int,                                  // Current stock count
    val price: Double,                                  // Selling price
    val costPrice: Double = 0.0,                        // Purchase cost (for profit tracking)
    val minQuantity: Int = 10,                          // Low-stock alert threshold
    val maxQuantity: Int = 100,                         // Max storage limit
    val lastUpdated: Long = System.currentTimeMillis(), // Timestamp of last update
    val description: String? = null,                    // Optional product description
    val supplierName: String? = null                    // Optional supplier name
) : Serializable
