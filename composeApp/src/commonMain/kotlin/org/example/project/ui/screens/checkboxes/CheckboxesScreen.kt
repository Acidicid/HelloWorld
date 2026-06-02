package org.example.project.ui.screens.checkboxes

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CheckboxesScreen(paddingValues: PaddingValues) {
    var checked1 by remember { mutableStateOf(false) }
    var checked2 by remember { mutableStateOf(true) }
    var checked3 by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = checked1, onCheckedChange = { checked1 = it })
            Spacer(Modifier.width(8.dp))
            Text("Option 1")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = checked2, onCheckedChange = { checked2 = it })
            Spacer(Modifier.width(8.dp))
            Text("Option 2 (default checked)")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = checked3, onCheckedChange = { checked3 = it })
            Spacer(Modifier.width(8.dp))
            Text("Option 3")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = false, onCheckedChange = null, enabled = false)
            Spacer(Modifier.width(8.dp))
            Text("Disabled", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f))
        }
    }
}