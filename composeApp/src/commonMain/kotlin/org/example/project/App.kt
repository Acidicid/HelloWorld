package org.example.project

import androidx.compose.runtime.Composable
import org.example.project.ui.screens.AppNavigation
import org.example.project.ui.theme.AppTheme

@Composable
fun App() {
    AppTheme {
        AppNavigation()
    }
}