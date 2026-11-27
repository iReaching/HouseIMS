package com.example.houseims.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "transactions")
data class Transaction (                                // Represents a stock transaction (either incoming or outgoing)
    @PrimaryKey(autoGenerate = true) val id: Long = 0,  // Unique identifier for the transaction
    val productId: Long,                                // Link to Product table
    val productName: String,                            // Snapshot of name at the time of transaction
    val type: Int = 1,                                  // 1 = IN (receieve/purchase), 2 = OUT (sell/usage)
    val quantity: Int,                                  // Number of items involved in the transaction (Amount moved in or out)
    val price: Double,                                  // Price per item at the time of transaction (Transaction value)
    val timestamp: Long = System.currentTimeMillis()    // Timestamp of when the transaction occurred
)  : Serializable {                                     // Serializable data class for Room database
    val isIncoming: Boolean                             // Computed property to check if the transaction is incoming (type == 1)
        get() = type == 1                               // Returns true if the transaction is incoming, false otherwise
    companion object {                                  // Companion object to hold constants for transaction types
        const val TYPE_IN = 1                           // Constant representing an incoming transaction (receiving/purchasing stock)
        const val TYPE_OUT = 2                          // Constant representing an outgoing transaction (selling/using stock)
    }                                                   
} // End of Transaction Serializable data class
