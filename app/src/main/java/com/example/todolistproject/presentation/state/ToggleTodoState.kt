package com.example.todolistproject.presentation.state

import com.example.todolistproject.domain.model.TodoItem

data class ToggleTodoState(
    val isLoading: Boolean = false,
    val error: String = ""
)
