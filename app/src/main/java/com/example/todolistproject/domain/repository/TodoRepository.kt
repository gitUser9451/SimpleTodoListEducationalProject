package com.example.todolistproject.domain.repository

import com.example.todolistproject.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}