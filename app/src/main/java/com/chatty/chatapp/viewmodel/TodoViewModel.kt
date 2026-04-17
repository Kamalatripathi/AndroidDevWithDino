package com.chatty.chatapp.viewmodel

import androidx.lifecycle.ViewModel
import com.chatty.chatapp.model.TodoTask
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TodoViewModel : ViewModel() {
    private val _todoList = MutableStateFlow<List<TodoTask>>(emptyList())
    val todoList: StateFlow<List<TodoTask>> = _todoList.asStateFlow()

    private var nextId = 0

    fun addTask(taskName: String) {
        if (taskName.isNotBlank()) {
            _todoList.update { list ->
                list + TodoTask(id = nextId++, task = taskName)
            }
        }
    }

    fun removeTask(task: TodoTask) {
        _todoList.update { list ->
            list.filter { it.id != task.id }
        }
    }

    fun toggleTaskCompletion(task: TodoTask) {
        _todoList.update { list ->
            list.map {
                if (it.id == task.id) it.copy(isCompleted = !it.isCompleted) else it
            }
        }
    }
}
