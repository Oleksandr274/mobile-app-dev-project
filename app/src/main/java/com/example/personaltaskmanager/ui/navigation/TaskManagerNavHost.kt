package com.example.personaltaskmanager.ui.navigation


import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.personaltaskmanager.services.ShakeDetectionSensorService
import com.example.personaltaskmanager.ui.HomeDestination
import com.example.personaltaskmanager.ui.HomeScreen
import com.example.personaltaskmanager.ui.TaskDetailsDestination
import com.example.personaltaskmanager.ui.TaskDetailsScreen
import com.example.personaltaskmanager.ui.TaskEditDestination
import com.example.personaltaskmanager.ui.TaskEditScreen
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
                navigateToTaskEntry = { navController.navigate(TaskEntryDestination.route) },
                navigateToTaskUpdate = {
                    navController.navigate("${TaskDetailsDestination.route}/${it}")
                }
            )
        }
        composable(route = TaskEntryDestination.route) {
            TaskEntryScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() })
        }

        composable(
            route = TaskDetailsDestination.routeWithArgs,
            arguments = listOf(navArgument(TaskDetailsDestination.taskIdArg) {
                type = NavType.IntType
            })
        ) {
            TaskDetailsScreen(
                navigateToEditTask = {
                    navController.navigate("${TaskEditDestination.route}/$it")
                },
                navigateBack = { navController.navigateUp() })
        }
        composable(
            route = TaskEditDestination.routeWithArgs,
            arguments = listOf(navArgument(TaskEditDestination.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            TaskEditScreen(navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() })
        }
    }
}