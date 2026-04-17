package com.chatty.chatapp.ui

// Standard Compose UI and Layout imports
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
// Material 3 components for the UI
import androidx.compose.material3.*
// Compose runtime for state management
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// ViewModel integration for Compose
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chatty.chatapp.viewmodel.TodoViewModel

/**
 * The main screen that displays the list of to-do items.
 */
@Composable
fun TodoScreen(
    // Callback function to handle navigation to the detail screen
    onNavigateToDetails: (Int) -> Unit,
    modifier: Modifier = Modifier,
    // The ViewModel that manages the business logic and state of this screen
    viewModel: TodoViewModel = viewModel()
) {
    // Observe the list of tasks from the ViewModel as a State
    val todoList by viewModel.todoList.collectAsState()
    // Local state to keep track of the text being typed in the input field
    var newTaskName by remember { mutableStateOf("") }

    // Main vertical container for the screen content
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Title of the screen
        Text(
            text = "To-Do List",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Row containing the input field and the "Add" button
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Text field for entering a new task name
            TextField(
                value = newTaskName,
                onValueChange = { newTaskName = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Enter a new task") },
                singleLine = true
            )
            // Small gap between input and button
            Spacer(modifier = Modifier.width(8.dp))
            // Button to add the task to the list
            Button(onClick = {
                // Only add the task if it's not empty or just whitespace
                if (newTaskName.isNotBlank()) {
                    viewModel.addTask(newTaskName)
                    // Clear the input field after adding
                    newTaskName = ""
                }
            }) {
                Text("Add")
            }
        }

        // Space between input section and list
        Spacer(modifier = Modifier.height(16.dp))

        // Efficiently display the list of tasks using LazyColumn (like a RecyclerView)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            // Add spacing between items in the list
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Iterate through the todoList and create a TodoItem for each task
            items(todoList, key = { it.id }) { task ->
                TodoItem(
                    task = task,
                    // Handle toggling the task's completion status
                    onToggleCompletion = { viewModel.toggleTaskCompletion(task) },
                    // Handle deleting the task
                    onDelete = { viewModel.removeTask(task) },
                    // Pass the navigation callback for when an item is clicked
                    onNavigateToDetails = onNavigateToDetails
                )
            }
        }
    }
}
