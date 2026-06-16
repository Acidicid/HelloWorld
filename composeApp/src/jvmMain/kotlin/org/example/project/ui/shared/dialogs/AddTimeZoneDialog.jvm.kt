package org.example.project.ui.shared.dialogs

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindow
import androidx.compose.ui.window.rememberDialogState
import org.example.project.ui.theme.AppTheme

@Composable
actual fun AddTimeZoneDialogWrapper(
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
) {
    DialogWindow(
        onCloseRequest = onDismiss,
        state = rememberDialogState(
            size = DpSize(450.dp, 550.dp)
        ),
        title = "Select Time Zone"
    ) {
        AppTheme {
            Surface(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier.padding(16.dp)) {
                    content()
                }
            }
        }
    }
}