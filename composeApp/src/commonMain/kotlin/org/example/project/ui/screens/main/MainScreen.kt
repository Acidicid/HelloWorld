package org.example.project.ui.screens.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.ui.screens.Screen

@Composable
fun MainScreen(
    paddingValues: PaddingValues,
    onNavigate: (String) -> Unit
) {
    val screens = listOf(
        Screen.Buttons,
        Screen.Checkboxes,
        Screen.Chips,
        Screen.Datepicker,
        Screen.Dialog,
        Screen.Divider,
        Screen.ProgressBar,
        Screen.RadioButtons,
        Screen.Switch,
        Screen.Timepicker,
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        items(screens.size) { index ->
            Button(
                onClick = { onNavigate(screens[index].route) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(screens[index].title)
            }
        }
    }
}