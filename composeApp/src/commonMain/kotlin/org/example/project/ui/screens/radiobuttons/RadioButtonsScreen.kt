package org.example.project.ui.screens.radiobuttons

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RadioButtonsScreen(paddingValues: PaddingValues) {
    val options = listOf("Option A", "Option B", "Option C")
    var selected by remember { mutableStateOf(options[0]) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                RadioButton(
                    selected = selected == option,
                    onClick = { selected = option }
                )
                Spacer(Modifier.width(8.dp))
                Text(option)
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Selected: $selected", style = MaterialTheme.typography.bodyLarge)
    }
}