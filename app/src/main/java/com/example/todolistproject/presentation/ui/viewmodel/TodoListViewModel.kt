package com.example.todolistproject.presentation.ui.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolistproject.core.UiState
import com.example.todolistproject.domain.usecase.GetTodoUseCase
import com.example.todolistproject.domain.usecase.ToggleTodoUseCase
import com.example.todolistproject.presentation.state.TodoListState
import com.example.todolistproject.presentation.state.ToggleTodoState
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

class TodoListViewModel @Inject constructor(private val getTodoUseCase: GetTodoUseCase, private val toggleTodoUseCase: ToggleTodoUseCase) : ViewModel() {
    private val _todoList = mutableStateOf(TodoListState())
    val todoList: State<TodoListState> get() = _todoList
    private val _toggleTodo = mutableStateOf(ToggleTodoState())
    val toggleTodo: State<ToggleTodoState> get() = _toggleTodo

    init {
        updateTodoList()
    }

    fun updateTodoList(){
        getTodoUseCase.invoke().onEach {
            when(it) {
                is UiState.Loading ->
                    _todoList.value = TodoListState(isLoading = true)
                is UiState.Success ->
                    _todoList.value = TodoListState(data = it.data)
                is UiState.Error ->
                    _todoList.value = TodoListState(error = it.message.toString())
            }
        }.launchIn(viewModelScope)
    }

    fun toggleTodo(id:Int){
        toggleTodoUseCase.invoke(id).onEach {
            when(it){
                is UiState.Loading ->
                    _toggleTodo.value = ToggleTodoState(isLoading = true)
                is UiState.Success -> {
                    updateTodoList()
                    _toggleTodo.value = ToggleTodoState()
                }
                is UiState.Error ->
                    _toggleTodo.value = ToggleTodoState(error = it.message.toString())
            }
        }.launchIn(viewModelScope)
    }
}