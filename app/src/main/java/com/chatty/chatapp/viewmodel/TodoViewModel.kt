package com.chatty.chatapp.viewmodel

// Import ViewModel to handle UI-related data in a lifecycle-conscious way
import androidx.lifecycle.ViewModel
import com.chatty.chatapp.model.TodoTask
// Import StateFlow components for reactive data streams
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel responsible for managing the state of the to-do list.
 * It survives configuration changes like screen rotations.
 */
class TodoViewModel : ViewModel() {
    // Private mutable state flow that holds the actual list of tasks
    private val _todoList = MutableStateFlow<List<TodoTask>>(emptyList())
    // Public read-only state flow that the UI observes
    val todoList: StateFlow<List<TodoTask>> = _todoList.asStateFlow()

    // Simple counter to assign unique IDs to each new task
    private var nextId = 0

    /**
     * Adds a new task to the list.
     * @param taskName The text of the task to be added.
     */
    fun addTask(taskName: String) {
        // Double-check that the task name isn't blank
        if (taskName.isNotBlank()) {
            // update() atomically modifies the list
            _todoList.update { list ->
                // Create a new list containing the old tasks plus the new one
                list + TodoTask(id = nextId++, task = taskName)
            }
        }
    }

    /**
     * Removes a specific task from the list.
     * @param task The task object to remove.
     */
    fun removeTask(task: TodoTask) {
        _todoList.update { list ->
            // Filter the list to keep only tasks that don't match the ID to be removed
            list.filter { it.id != task.id }
        }
    }

    /**
     * Toggles the completion status (checked/unchecked) of a task.
     * @param task The task to be toggled.
     */
    fun toggleTaskCompletion(task: TodoTask) {
        _todoList.update { list ->
            // Create a new list where only the target task's isCompleted flag is flipped
            list.map {
                if (it.id == task.id) it.copy(isCompleted = !it.isCompleted) else it
            }
        }
    }
}
