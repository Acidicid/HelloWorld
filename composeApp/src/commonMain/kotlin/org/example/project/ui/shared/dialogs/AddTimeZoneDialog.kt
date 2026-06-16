package org.example.project.ui.shared.dialogs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.TimeZoneHelperImpl

// expect — кожна платформа реалізує по-своєму
@Composable
expect fun AddTimeZoneDialogWrapper(
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
)

// Спільна логіка діалогу для всіх платформ
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTimeZoneDialog(
    onDismiss: () -> Unit,
    onZoneSelected: (String) -> Unit
) {
    val helper = remember { TimeZoneHelperImpl() }
    var searchQuery by remember { mutableStateOf("") }
    val allZones = remember { helper.getTimeZoneStrings() }
    val filteredZones = remember(searchQuery) {
        if (searchQuery.isBlank()) allZones
        else allZones.filter { it.contains(searchQuery, ignoreCase = true) }
    }

    AddTimeZoneDialogWrapper(onDismiss = onDismiss) {
        Column(modifier = Modifier.padding(8.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search...") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(8.dp))
            LazyColumn(modifier = Modifier.height(300.dp)) {
                items(filteredZones) { zone ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onZoneSelected(zone) }
                            .padding(vertical = 12.dp, horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = zone,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}