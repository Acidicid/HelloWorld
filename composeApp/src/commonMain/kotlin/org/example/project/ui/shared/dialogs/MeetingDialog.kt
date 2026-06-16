package org.example.project.ui.shared.dialogs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// expect — кожна платформа реалізує по-своєму
@Composable
expect fun MeetingDialogWrapper(
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
)

// Спільна логіка для всіх платформ
@Composable
fun MeetingDialog(
    hours: List<Int>,
    onDismiss: () -> Unit
) {
    MeetingDialogWrapper(onDismiss = onDismiss) {
        Column(modifier = Modifier.padding(8.dp)) {
            if (hours.isEmpty()) {
                Text(
                    text = "No suitable time found\nfor all selected zones.",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                Text(
                    text = "Good hours for everyone:",
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                    items(hours) { hour ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        ) {
                            Text(
                                text = "${hour.toString().padStart(2, '0')}:00" +
                                        " — ${(hour + 1).toString().padStart(2, '0')}:00",
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}