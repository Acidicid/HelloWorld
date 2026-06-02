package org.example.project.ui.screens

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import org.example.project.ui.screens.buttons.ButtonsScreen
import org.example.project.ui.screens.checkboxes.CheckboxesScreen
import org.example.project.ui.screens.chips.ChipsScreen
import org.example.project.ui.screens.datepicker.DatepickerScreen
import org.example.project.ui.screens.dialog.DialogScreen
import org.example.project.ui.screens.divider.DividerScreen
import org.example.project.ui.screens.main.MainScreen
import org.example.project.ui.screens.progressbar.ProgressBarScreen
import org.example.project.ui.screens.radiobuttons.RadioButtonsScreen
import org.example.project.ui.screens.switch_.SwitchScreen
import org.example.project.ui.screens.timepicker.TimepickerScreen

sealed class Screen(val route: String, val title: String) {
    object Main : Screen("main", "Main")
    object Buttons : Screen("buttons", "Buttons")
    object Checkboxes : Screen("checkboxes", "Checkboxes")
    object Chips : Screen("chips", "Chips")
    object Datepicker : Screen("datepicker", "Datepicker")
    object Dialog : Screen("dialog", "Dialog")
    object Divider : Screen("divider", "Divider")
    object ProgressBar : Screen("progress_bar", "Progress bar")
    object RadioButtons : Screen("radio_buttons", "Radio buttons")
    object Switch : Screen("switch", "Switch")
    object Timepicker : Screen("timepicker", "Timepicker")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val title = when (currentRoute) {
        Screen.Buttons.route -> Screen.Buttons.title
        Screen.Checkboxes.route -> Screen.Checkboxes.title
        Screen.Chips.route -> Screen.Chips.title
        Screen.Datepicker.route -> Screen.Datepicker.title
        Screen.Dialog.route -> Screen.Dialog.title
        Screen.Divider.route -> Screen.Divider.title
        Screen.ProgressBar.route -> Screen.ProgressBar.title
        Screen.RadioButtons.route -> Screen.RadioButtons.title
        Screen.Switch.route -> Screen.Switch.title
        Screen.Timepicker.route -> Screen.Timepicker.title
        else -> Screen.Main.title
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (currentRoute != Screen.Main.route) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Main.route,
        ) {
            composable(Screen.Main.route) {
                MainScreen(
                    paddingValues = paddingValues,
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            composable(Screen.Buttons.route) {
                ButtonsScreen(
                    paddingValues = paddingValues,
                    onShowSnackbar = { message ->
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                message = message,
                                duration = SnackbarDuration.Short
                            )
                        }
                    }
                )
            }
            composable(Screen.Checkboxes.route) {
                CheckboxesScreen(paddingValues = paddingValues)
            }
            composable(Screen.Chips.route) {
                ChipsScreen(paddingValues = paddingValues)
            }
            composable(Screen.Datepicker.route) {
                DatepickerScreen(paddingValues = paddingValues)
            }
            composable(Screen.Dialog.route) {
                DialogScreen(paddingValues = paddingValues)
            }
            composable(Screen.Divider.route) {
                DividerScreen(paddingValues = paddingValues)
            }
            composable(Screen.ProgressBar.route) {
                ProgressBarScreen(paddingValues = paddingValues)
            }
            composable(Screen.RadioButtons.route) {
                RadioButtonsScreen(paddingValues = paddingValues)
            }
            composable(Screen.Switch.route) {
                SwitchScreen(paddingValues = paddingValues)
            }
            composable(Screen.Timepicker.route) {
                TimepickerScreen(paddingValues = paddingValues)
            }
        }
    }
}