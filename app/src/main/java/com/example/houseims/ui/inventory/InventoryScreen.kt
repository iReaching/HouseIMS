package com.example.houseims.ui.inventory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.houseims.R
import com.example.houseims.ui.theme.Sage

@Composable
internal fun InventoryScreen(
    query: String,
    onQueryChange: (String) -> Unit,
    items: List<StoredItem>,
    onAddItem: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Scaffold { insets ->
        Box(Modifier.fillMaxSize().padding(insets).imePadding(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier.widthIn(max = 640.dp).fillMaxWidth(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 32.dp)
            ) {
                item {
                    Column(
                        Modifier.fillMaxWidth().background(colors.primaryContainer, RoundedCornerShape(24.dp))
                            .padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(stringResource(R.string.app_name), color = Sage,
                            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                stringResource(R.string.find_title),
                                modifier = Modifier.weight(1f).semantics { heading() },
                                style = MaterialTheme.typography.displaySmall,
                                fontFamily = FontFamily.Serif,
                                color = colors.onPrimaryContainer
                            )
                            Icon(painterResource(R.drawable.ic_shelf), contentDescription = null,
                                modifier = Modifier.padding(start = 8.dp).size(72.dp), tint = Sage)
                        }
                        OutlinedTextField(
                            value = query, onValueChange = onQueryChange,
                            modifier = Modifier.fillMaxWidth(), singleLine = true,
                            label = { Text(stringResource(R.string.search_items)) },
                            leadingIcon = {
                                Icon(painterResource(R.drawable.ic_search), contentDescription = null)
                            },
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = colors.onPrimaryContainer,
                                unfocusedTextColor = colors.onPrimaryContainer,
                                focusedLabelColor = Sage, unfocusedLabelColor = Sage,
                                focusedBorderColor = Sage, unfocusedBorderColor = Sage,
                                focusedLeadingIconColor = Sage, unfocusedLeadingIconColor = Sage,
                                cursorColor = Sage
                            )
                        )
                        if (query.isNotBlank() && items.isEmpty()) {
                            Text(stringResource(R.string.no_items_found), color = colors.onPrimaryContainer,
                                style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                item {
                    Row(
                        Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(stringResource(R.string.sample_items), modifier = Modifier.weight(1f).semantics { heading() },
                            style = MaterialTheme.typography.headlineSmall, fontFamily = FontFamily.Serif)
                        FilledTonalButton(
                            onClick = onAddItem,
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = colors.primary, contentColor = colors.onPrimary)
                        ) { Text(stringResource(R.string.add_item)) }
                    }
                }
                items(items, key = { it.locationId }) { item ->
                    Column(Modifier.fillMaxWidth().semantics(mergeDescendants = true) {}.padding(vertical = 16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(item.name, modifier = Modifier.weight(1f),
                                style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            Text(stringResource(R.string.quantity_here, item.quantity),
                                modifier = Modifier.background(colors.surfaceVariant, RoundedCornerShape(8.dp))
                                    .padding(horizontal = 9.dp, vertical = 3.dp),
                                color = colors.onSurfaceVariant, style = MaterialTheme.typography.labelMedium)
                        }
                        Row(Modifier.padding(top = 5.dp), verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                            Icon(painterResource(R.drawable.ic_pin), contentDescription = null,
                                modifier = Modifier.size(17.dp), tint = colors.primary)
                            Text(item.spot, color = colors.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    HorizontalDivider(color = colors.outlineVariant)
                }
            }
        }
    }
}
