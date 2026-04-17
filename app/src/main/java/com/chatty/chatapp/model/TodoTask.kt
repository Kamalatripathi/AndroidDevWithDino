package com.chatty.chatapp.model

/**
 * Data class representing a single to-do task.
 * @param id Unique identifier for the task.
 * @param task The descriptive name or text of the task.
 * @param isCompleted Status of the task (true if finished, false otherwise).
 */
data class TodoTask(
    val id: Int,
    val task: String,
    val isCompleted: Boolean = false
)
