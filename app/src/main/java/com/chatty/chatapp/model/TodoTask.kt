package com.chatty.chatapp.model

data class TodoTask(
    val id: Int,
    val task: String,
    val isCompleted: Boolean = false
)
