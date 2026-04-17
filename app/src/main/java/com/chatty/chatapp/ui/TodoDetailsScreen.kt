package com.chatty.chatapp.ui

// Standard Compose layout imports
import androidx.compose.foundation.layout.*
// Import Icons for the UI elements
import androidx.compose.material.icons.Icons
// Import the back arrow icon specifically
import androidx.compose.material.icons.filled.ArrowBack
// Import Material 3 components
import androidx.compose.material3.*
// Compose runtime for building UI
import androidx.compose.runtime.Composable
// Alignment and Modifier for positioning UI elements
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
// Unit for density-independent pixels
import androidx.compose.ui.unit.dp

/**
 * Screen that displays detailed information about a specific task.
 * Uses ExperimentalMaterial3Api for the TopAppBar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoDetailsScreen(
    // The ID of the task to display (passed via navigation)
    taskId: Int?,
    // Callback to navigate back to the previous screen
    onNavigateBack: () -> Unit
) {
    // Scaffold provides the basic Material Design visual layout structure
    Scaffold(
        // The top bar shown at the top of the screen
        topBar = {
            TopAppBar(
                // Title text shown in the top bar
                title = { Text("Task Details") },
                // Icon button on the left of the top bar to handle back navigation
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        // Display the back arrow icon
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        // Vertical layout container for the detail content
        Column(
            modifier = Modifier
                .fillMaxSize()
                // Apply the padding provided by the Scaffold (avoids topBar overlap)
                .padding(innerPadding)
                .padding(16.dp),
            // Center content horizontally and vertically
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Display the task ID if it exists, otherwise show an error message
            Text(
                text = if (taskId != null) "Details for Task ID: $taskId" else "Task not found",
                style = MaterialTheme.typography.headlineSmall
            )
            // Add vertical space before the button
            Spacer(modifier = Modifier.height(16.dp))
            // Button to return to the previous screen
            Button(onClick = onNavigateBack) {
                Text("Go Back")
            }
        }
    }
}
