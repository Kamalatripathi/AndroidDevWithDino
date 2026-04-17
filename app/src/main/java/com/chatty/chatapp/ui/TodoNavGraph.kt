package com.chatty.chatapp.ui

// Import Compose runtime for building UI components
import androidx.compose.runtime.Composable
// Import Modifier for UI layout adjustments
import androidx.compose.ui.Modifier
// Import Navigation components for handling screen transitions
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

/**
 * Sealed class defining the available screens and their routes for navigation.
 */
sealed class Screen(val route: String) {
    // Route for the main Todo list screen
    object TodoList : Screen("todo_list")
    // Route for the detail screen, including a dynamic taskId parameter
    object TodoDetails : Screen("todo_details/{taskId}") {
        // Helper function to create the actual route string with a specific ID
        fun createRoute(taskId: Int) = "todo_details/$taskId"
    }
}

/**
 * The main Navigation Graph of the application.
 * Defines which Composable is shown for each route.
 */
@Composable
fun TodoNavGraph(
    modifier: Modifier = Modifier,
    // navController manages app navigation and the back stack
    navController: NavHostController = rememberNavController()
) {
    // NavHost is a container that swaps out content based on the current route
    NavHost(
        navController = navController,
        // The first screen to display when the app starts
        startDestination = Screen.TodoList.route,
        modifier = modifier
    ) {
        // Define the Composable for the Todo List route
        composable(Screen.TodoList.route) {
            TodoScreen(
                // Action to perform when a task is clicked: navigate to details
                onNavigateToDetails = { taskId ->
                    navController.navigate(Screen.TodoDetails.createRoute(taskId))
                }
            )
        }
        // Define the Composable for the Todo Details route with arguments
        composable(Screen.TodoDetails.route) { backStackEntry ->
            // Extract the taskId from the navigation arguments
            val taskId = backStackEntry.arguments?.getString("taskId")?.toIntOrNull()
            // Display the Details screen
            TodoDetailsScreen(
                taskId = taskId,
                // Action to perform when the user wants to go back
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
