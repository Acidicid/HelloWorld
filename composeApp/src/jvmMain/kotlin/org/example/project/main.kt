package org.example.project

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyShortcut
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.MenuBar
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import org.example.project.ui.theme.AppTheme

fun main() = application {
    val windows = remember { mutableStateListOf(1) }
    var nextId by remember { mutableStateOf(2) }

    windows.forEach { windowId ->
        Window(
            onCloseRequest = {
                windows.remove(windowId)
                if (windows.isEmpty()) exitApplication()
            },
            state = rememberWindowState(
                size = DpSize(800.dp, 600.dp)
            ),
            title = "Meeting's time finder"
        ) {
            MenuBar {
                Menu("File") {
                    Item(
                        text = "New Window",
                        shortcut = KeyShortcut(Key.N, ctrl = true),
                        onClick = { windows.add(nextId++) }
                    )
                    Separator()
                    Item(
                        text = "Exit",
                        shortcut = KeyShortcut(Key.Q, ctrl = true),
                        onClick = { exitApplication() }
                    )
                }
                Menu("View") {
                    Item(
                        text = "World Clocks",
                        shortcut = KeyShortcut(Key.One, ctrl = true),
                        onClick = { }
                    )
                    Item(
                        text = "Find Meeting",
                        shortcut = KeyShortcut(Key.Two, ctrl = true),
                        onClick = { }
                    )
                }
            }

            AppTheme {
                App()
            }
        }
    }
}