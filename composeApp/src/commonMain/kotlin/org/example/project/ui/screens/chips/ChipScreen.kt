package org.example.project.ui.screens.chips

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChipsScreen(paddingValues: PaddingValues) {
    var selected1 by remember { mutableStateOf(false) }
    var selected2 by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Assist Chip", style = MaterialTheme.typography.labelLarge)
        AssistChip(onClick = {}, label = { Text("Assist Chip") })

        Text("Filter Chips", style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = selected1, onClick = { selected1 = !selected1 }, label = { Text("Filter 1") })
            FilterChip(selected = selected2, onClick = { selected2 = !selected2 }, label = { Text("Filter 2") })
        }

        Text("Input Chip", style = MaterialTheme.typography.labelLarge)
        InputChip(selected = false, onClick = {}, label = { Text("Input Chip") })

        Text("Suggestion Chip", style = MaterialTheme.typography.labelLarge)
        SuggestionChip(onClick = {}, label = { Text("Suggestion Chip") })
    }
}