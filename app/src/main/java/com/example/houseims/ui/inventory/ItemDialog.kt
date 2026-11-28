package com.example.houseims.ui.inventory

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.houseims.R
import com.example.houseims.data.StoredItem

@Composable
internal fun ItemDialog(
    original: StoredItem?,
    saving: Boolean,
    writeFailed: Boolean,
    onDismiss: () -> Unit,
    onSave: (String, String, Int) -> Unit,
    onRemove: () -> Unit
) {
    var name by rememberSaveable { mutableStateOf(original?.name.orEmpty()) }
    var spot by rememberSaveable { mutableStateOf(original?.spot.orEmpty()) }
    var quantity by rememberSaveable { mutableStateOf((original?.quantity ?: 1).toString()) }
    var confirmingRemoval by rememberSaveable { mutableStateOf(false) }
    val count = quantity.toIntOrNull()?.takeIf { it > 0 }

    if (confirmingRemoval && original != null) {
        AlertDialog(
            onDismissRequest = { if (!saving) confirmingRemoval = false },
            title = { Text(stringResource(R.string.remove_item)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(stringResource(R.string.confirm_remove, original.name, original.spot))
                    if (writeFailed) Text(stringResource(R.string.write_error), color = MaterialTheme.colorScheme.error)
                }
            },
            confirmButton = { TextButton(onClick = onRemove, enabled = !saving) { Text(stringResource(R.string.remove)) } },
            dismissButton = {
                TextButton(onClick = { confirmingRemoval = false }, enabled = !saving) { Text(stringResource(android.R.string.cancel)) }
            }
        )
        return
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(if (original == null) R.string.add_item else R.string.edit_item)) },
        text = {
            Column(
                Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(value = name, onValueChange = { name = it },
                    label = { Text(stringResource(R.string.item_name)) },
                    modifier = Modifier.fillMaxWidth(), singleLine = true, enabled = !saving)
                OutlinedTextField(value = spot, onValueChange = { spot = it },
                    label = { Text(stringResource(R.string.storage_spot)) },
                    placeholder = { Text(stringResource(R.string.spot_example)) },
                    modifier = Modifier.fillMaxWidth(), singleLine = true, enabled = !saving)
                OutlinedTextField(value = quantity, onValueChange = { quantity = it },
                    label = { Text(stringResource(R.string.quantity)) },
                    isError = count == null,
                    supportingText = if (count == null) ({ Text(stringResource(R.string.invalid_quantity)) }) else null,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(), singleLine = true, enabled = !saving)
                if (original != null) {
                    TextButton(onClick = { confirmingRemoval = true }, enabled = !saving) {
                        Text(stringResource(R.string.remove_item), color = MaterialTheme.colorScheme.error)
                    }
                }
                if (writeFailed) Text(stringResource(R.string.write_error), color = MaterialTheme.colorScheme.error)
            }
        },
        confirmButton = {
            Button(
                onClick = { if (count != null) onSave(name.trim(), spot.trim(), count) },
                enabled = !saving && name.isNotBlank() && spot.isNotBlank() && count != null
            ) { Text(stringResource(R.string.save_item)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss, enabled = !saving) { Text(stringResource(android.R.string.cancel)) }
        }
    )
}
