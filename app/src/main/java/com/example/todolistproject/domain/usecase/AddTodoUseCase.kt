package com.example.todolistproject.domain.usecase

import com.example.todolistproject.core.UiState
import com.example.todolistproject.domain.model.TodoItem
import com.example.todolistproject.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AddTodoUseCase @Inject constructor(private val repository: TodoRepository) {
    operator fun invoke(todoItem: TodoItem): Flow<UiState<Unit>> = flow {
        emit(UiState.Loading())
        try {
            emit(UiState.Success(repository.addTodo(todoItem)))
        }
        catch (e: Exception){
            emit(UiState.Error(error = e.message))
        }
    }
}