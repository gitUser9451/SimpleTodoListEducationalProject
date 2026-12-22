package com.example.todolistproject.presentation.state

data class RemoveTodoState(
    val isLoading: Boolean = false,
    val error: String = ""
)
