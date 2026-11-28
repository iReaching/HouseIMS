package com.example.houseims.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Product::class, Location::class], version = 1)
internal abstract class InventoryDatabase : RoomDatabase() {
    abstract fun inventory(): InventoryDao

    companion object {
        @Volatile private var instance: InventoryDatabase? = null

        fun open(context: Context): InventoryDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext, InventoryDatabase::class.java, "household.db"
            ).build().also { instance = it }
        }
    }
}
