package org.example.project.ui.screens.timepicker

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimepickerScreen(paddingValues: PaddingValues) {
    var showDialog by remember { mutableStateOf(false) }
    var selectedTime by remember { mutableStateOf("No time selected") }
    val timePickerState = rememberTimePickerState(initialHour = 12, initialMinute = 0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Selected: $selectedTime")
        Button(onClick = { showDialog = true }) {
            Text("Open Time Picker")
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(onClick = {
                    selectedTime = "${timePickerState.hour}:${timePickerState.minute.toString().padStart(2, '0')}"
                    showDialog = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) { Text("Cancel") }
            },
            text = { TimePicker(state = timePickerState) }
        )
    }
}