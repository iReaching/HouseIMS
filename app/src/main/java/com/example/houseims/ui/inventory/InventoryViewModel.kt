package com.example.houseims.ui.inventory

import android.app.Application
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.houseims.data.InventoryDatabase
import com.example.houseims.data.StoredItem
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

internal data class ItemEditor(val original: StoredItem?)

internal class InventoryViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = InventoryDatabase.open(application).inventory()
    private var observer: Job? = null

    var items by mutableStateOf<List<StoredItem>?>(null)
        private set
    var readFailed by mutableStateOf(false)
        private set
    var editor by mutableStateOf<ItemEditor?>(null)
        private set
    var saving by mutableStateOf(false)
        private set
    var writeFailed by mutableStateOf(false)
        private set

    init { load() }

    fun load() {
        observer?.cancel()
        readFailed = false
        observer = viewModelScope.launch {
            dao.observeItems().catch { error ->
                Log.e("HouseIMS", "Could not load inventory", error)
                readFailed = true
            }.collect { items = it }
        }
    }

    fun openEditor(item: StoredItem?) {
        writeFailed = false
        editor = ItemEditor(item)
    }

    fun dismissEditor() {
        if (!saving) editor = null
    }

    fun save(name: String, spot: String, quantity: Int) {
        val current = editor ?: return
        write { dao.save(current.original?.locationId, name, spot, quantity) }
    }

    fun remove() {
        val id = editor?.original?.locationId ?: return
        write { check(dao.remove(id) == 1) }
    }

    private fun write(action: suspend () -> Unit) {
        if (saving) return
        saving = true
        writeFailed = false
        viewModelScope.launch {
            try {
                action()
                editor = null
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                Log.e("HouseIMS", "Could not update inventory", error)
                writeFailed = true
            } finally {
                saving = false
            }
        }
    }
}
