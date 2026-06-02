package org.example.project.ui.screens.progressbar

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProgressBarScreen(paddingValues: PaddingValues) {
    var progress by remember { mutableStateOf(0.3f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Linear Progress (determinate)")
        LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())

        Text("Linear Progress (indeterminate)")
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())

        Text("Circular Progress (determinate)")
        CircularProgressIndicator(progress = { progress })

        Text("Circular Progress (indeterminate)")
        CircularProgressIndicator()

        Slider(
            value = progress,
            onValueChange = { progress = it },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Progress: ${(progress * 100).toInt()}%")
    }
}