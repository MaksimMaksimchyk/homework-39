package com.example.homework_39

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainActivityNavigation()
        }
    }
}

@Composable
fun MainActivityNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "TaskListScreen") {
        composable("TaskListScreen") { backStackEntry ->
            TaskListScreen(
                navController = navController
            ) { taskId ->
                navController.navigate("TaskDetailsScreen/$taskId")
            }

        }

        composable("TaskDetailsScreen/{taskId}") { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId")?.toInt() ?: 0
            TaskDetailsScreen(
                navController = navController,
                taskId = taskId
            )
        }
    }
}