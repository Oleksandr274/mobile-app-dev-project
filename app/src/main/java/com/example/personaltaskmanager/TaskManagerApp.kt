package com.example.personaltaskmanager

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.personaltaskmanager.ui.navigation.TaskManagerNavHost

/**
 * Top level composable that represents screens for the application.
 */

@Composable
fun TaskManagerApp(navController: NavHostController = rememberNavController()) {
    TaskManagerNavHost(navController = navController)
}


