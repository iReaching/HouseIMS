package com.example.houseims.ui.inventory

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.houseims.R

@Composable
internal fun AddItemDialog(
    onDismiss: () -> Unit,
    onSave: ((name: String, spot: String) -> Unit)? = null
) {
    var name by rememberSaveable { mutableStateOf("") }
    var spot by rememberSaveable { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.add_item)) },
        text = {
            Column(
                Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(value = name, onValueChange = { name = it },
                    label = { Text(stringResource(R.string.item_name)) },
                    modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = spot, onValueChange = { spot = it },
                    label = { Text(stringResource(R.string.storage_spot)) },
                    placeholder = { Text(stringResource(R.string.spot_example)) },
                    modifier = Modifier.fillMaxWidth(), singleLine = true)
                if (onSave == null) {
                    Text(stringResource(R.string.save_preview), style = MaterialTheme.typography.bodySmall)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave?.invoke(name.trim(), spot.trim()) },
                enabled = onSave != null && name.isNotBlank() && spot.isNotBlank()
            ) { Text(stringResource(R.string.save_item)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(android.R.string.cancel)) }
        }
    )
}
