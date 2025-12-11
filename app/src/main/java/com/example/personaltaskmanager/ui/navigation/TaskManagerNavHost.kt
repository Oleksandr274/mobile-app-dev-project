package com.example.personaltaskmanager.ui.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.personaltaskmanager.ui.HomeDestination
import com.example.personaltaskmanager.ui.HomeScreen
import com.example.personaltaskmanager.ui.TaskEntryDestination
import com.example.personaltaskmanager.ui.TaskEntryScreen

/**
 * Provides Navigation graph for the application.
 */

@Composable
fun TaskManagerNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
){
    NavHost(
        navController = navController, startDestination = HomeDestination.route, modifier = modifier
    ){
        composable(route = HomeDestination.route) {
            HomeScreen(
                navigateToTaskEntry = { navController.navigate(TaskEntryDestination.route) }
            )
        }
        composable(route = TaskEntryDestination.route) {
            TaskEntryScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() })
        }
    }
}