package com.example.todolistproject.domain.usecase

import com.example.todolistproject.domain.repository.TodoRepository

class ToggleTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id:Int) = repository.toggleTodo(id)
}