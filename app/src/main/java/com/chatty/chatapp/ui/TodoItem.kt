package com.chatty.chatapp.ui

// Standard Compose layout imports
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
// Icons for visual elements like buttons
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
// Material 3 components for the UI design
import androidx.compose.material3.*
// Compose runtime for creating UI components
import androidx.compose.runtime.Composable
// Alignment and Modifier for positioning and styling
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
// Text styling for effects like line-through (strikethrough)
import androidx.compose.ui.text.style.TextDecoration
// Unit for specifying sizes in density-independent pixels
import androidx.compose.ui.unit.dp
// Local project model representing a single task
import com.chatty.chatapp.model.TodoTask

/**
 * Composable that represents a single item in the to-do list.
 */
@Composable
fun TodoItem(
    // The data object for the task (id, name, completion status)
    task: TodoTask,
    // Callback when the checkbox is clicked
    onToggleCompletion: () -> Unit,
    // Callback when the delete icon is clicked
    onDelete: () -> Unit,
    // Callback when the entire card is clicked to show details
    onNavigateToDetails: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // Card acts as a container with a background, elevation, and rounded corners
    Card(
        modifier = modifier
            .fillMaxWidth()
            // Add vertical padding between items in the list
            .padding(vertical = 4.dp),
        // Add a slight shadow to make it look lifted
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        // Make the entire card clickable to trigger navigation
        onClick = { onNavigateToDetails(task.id) }
    ) {
        // Horizontal arrangement for the checkbox, text, and delete button
        Row(
            modifier = Modifier
                .padding(16.dp) // Internal padding within the card
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically // Center all items vertically
        ) {
            // Checkbox to show and toggle the task's completion status
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = { onToggleCompletion() }
            )
            // The task name text
            Text(
                text = task.task,
                modifier = Modifier
                    .weight(1f) // Take up all remaining horizontal space
                    .padding(start = 8.dp),
                style = MaterialTheme.typography.bodyLarge.copy(
                    // Apply line-through effect if the task is completed
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else null
                )
            )
            // Button to delete the task
            IconButton(onClick = onDelete) {
                // Display a trash can icon for deleting
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete Task"
                )
            }
        }
    }
}
