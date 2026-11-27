package com.example.houseims.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "categories")                           // Represents a product category in the inventory
data class Category(                                        // Serializable data class for Room database
    @PrimaryKey(autoGenerate = true) val id: Long = 0,      // Unique identifier for the category
    val name: String,                                       // Category name
    val description: String? = null                         // Optional category description
) : Serializable
