package org.example.project.ui.screens.buttons

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ButtonsScreen(
    paddingValues: PaddingValues,
    onShowSnackbar: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = { onShowSnackbar("Filled button clicked") }) {
            Text("Filled Button")
        }
        FilledTonalButton(onClick = { onShowSnackbar("Tonal button clicked") }) {
            Text("Filled Tonal Button")
        }
        OutlinedButton(onClick = { onShowSnackbar("Outlined button clicked") }) {
            Text("Outlined Button")
        }
        TextButton(onClick = { onShowSnackbar("Text button clicked") }) {
            Text("Text Button")
        }
        ElevatedButton(onClick = { onShowSnackbar("Elevated button clicked") }) {
            Text("Elevated Button")
        }
    }
}