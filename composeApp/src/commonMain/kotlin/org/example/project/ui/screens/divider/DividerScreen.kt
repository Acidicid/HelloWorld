package org.example.project.ui.screens.divider

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DividerScreen(paddingValues: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Horizontal Divider")
        HorizontalDivider()
        Text("Item 1")
        HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.primary)
        Text("Item 2")
        HorizontalDivider(thickness = 4.dp)
        Text("Item 3")

        Spacer(Modifier.height(16.dp))
        Text("Vertical Divider")
        Row(modifier = Modifier.height(50.dp)) {
            Text("Left")
            VerticalDivider(modifier = Modifier.padding(horizontal = 8.dp))
            Text("Right")
        }
    }
}