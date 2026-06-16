package org.example.project.ui.screens.meeting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.TimeZoneHelperImpl
import org.example.project.ui.components.AddTimeZoneDialog
import org.example.project.ui.components.HourSelector
import org.example.project.ui.components.MeetingResultDialog

@Composable
fun MeetingScreen(modifier: Modifier = Modifier) {
    val helper = remember { TimeZoneHelperImpl() }

    var startHour by remember { mutableStateOf(8) }
    var endHour by remember { mutableStateOf(18) }
    var selectedZones by remember { mutableStateOf(listOf<String>()) }
    var showAddDialog by remember { mutableStateOf(false) }
    var showResultDialog by remember { mutableStateOf(false) }
    var meetingHours by remember { mutableStateOf(listOf<Int>()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Вибір інтервалу часу
        Text(
            text = "Select Time Range",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            HourSelector(
                label = "Start",
                hour = startHour,
                onHourChange = { startHour = it },
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "—",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            HourSelector(
                label = "End",
                hour = endHour,
                onHourChange = { endHour = it },
                modifier = Modifier.weight(1f)
            )
        }

        HorizontalDivider()

        // Вибрані зони для перевірки
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Zones to check (${selectedZones.size})",
                style = MaterialTheme.typography.titleMedium
            )
            IconButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add zone")
            }
        }

        if (selectedZones.isEmpty()) {
            Text(
                text = "Add at least one timezone to search.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            selectedZones.forEach { zone ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Text(
                        text = zone,
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(Modifier.weight(1f))

        // Кнопка пошуку
        Button(
            onClick = {
                meetingHours = helper.search(startHour, endHour, selectedZones)
                showResultDialog = true
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = selectedZones.isNotEmpty() && startHour < endHour
        ) {
            Text("Find Meeting Time")
        }
    }

    // Діалог вибору зон
    if (showAddDialog) {
        AddTimeZoneDialog(
            onDismiss = { showAddDialog = false },
            onZoneSelected = { zone ->
                if (zone !in selectedZones) {
                    selectedZones = selectedZones + zone
                }
                showAddDialog = false
            }
        )
    }

    // Діалог результату
    if (showResultDialog) {
        MeetingResultDialog(
            hours = meetingHours,
            onDismiss = { showResultDialog = false }
        )
    }
}