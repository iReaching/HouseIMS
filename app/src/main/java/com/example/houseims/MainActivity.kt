package com.example.houseims

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.houseims.ui.inventory.InventoryHome
import com.example.houseims.ui.inventory.InventoryViewModel
import com.example.houseims.ui.theme.HouseIMSTheme

class MainActivity : ComponentActivity() {
    private val inventory by viewModels<InventoryViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HouseIMSTheme {
                InventoryHome(inventory)
            }
        }
    }
}
