package com.example.todolistproject.presentation.state

import com.example.todolistproject.domain.model.TodoItem

data class TodoListState(
    val isLoading: Boolean = false,
    val data: List<TodoItem>? = null,
    val error: String = ""
)
