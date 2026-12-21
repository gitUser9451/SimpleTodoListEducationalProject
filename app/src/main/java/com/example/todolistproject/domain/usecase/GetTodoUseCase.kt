package com.example.todolistproject.domain.usecase

import com.example.todolistproject.core.UiState
import com.example.todolistproject.domain.model.TodoItem
import com.example.todolistproject.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetTodoUseCase @Inject constructor(private val repository: TodoRepository) {
    operator fun invoke(): Flow<UiState<List<TodoItem>>> = flow {
        emit(UiState.Loading())
        try {
            emit(UiState.Success(repository.getTodos()))
        }
        catch (e: Exception){
            emit(UiState.Error(emptyList(), e.message))
        }
    }
}