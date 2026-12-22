package com.example.todolistproject.presentation.state

data class AddTodoState(
    val isLoading: Boolean = false,
    val error: String = ""
)
