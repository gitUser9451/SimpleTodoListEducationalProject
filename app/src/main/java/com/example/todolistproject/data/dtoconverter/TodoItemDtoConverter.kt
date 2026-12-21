package com.example.todolistproject.data.dtoconverter

import com.example.todolistproject.data.model.TodoItemDto
import com.example.todolistproject.domain.model.TodoItem

fun convertTodoItemDto(todoItemDto: TodoItemDto): TodoItem = with(todoItemDto) {
        TodoItem(id, title, description, isCompleted)
    }