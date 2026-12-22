package com.example.todolistproject.data.repository

import com.example.todolistproject.data.dtoconverter.convertTodoItem
import com.example.todolistproject.data.dtoconverter.convertTodoItemDto
import com.example.todolistproject.data.local.TodoJsonDataSource
import com.example.todolistproject.domain.model.TodoItem
import com.example.todolistproject.domain.repository.TodoRepository
import javax.inject.Inject

class TodoRepositoryImpl @Inject constructor(val todoJsonDataSource: TodoJsonDataSource) : TodoRepository {
    override suspend fun getTodos(): List<TodoItem> = todoJsonDataSource.getTodos().map(::convertTodoItemDto)

    override suspend fun toggleTodo(id: Int) = todoJsonDataSource.toggleTodo(id)

    override suspend fun addTodo(todoItem: TodoItem) = todoJsonDataSource.addTodo(convertTodoItem(todoItem))

    override suspend fun removeTodo(id: Int) = todoJsonDataSource.removeTodo(id)
}