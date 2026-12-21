package com.example.todolistproject.domain.usecase

import com.example.todolistproject.domain.model.TodoItem
import com.example.todolistproject.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(): List<TodoItem> = repository.getTodos()
}