package com.example.todolistproject.presentation.ui.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolistproject.core.UiState
import com.example.todolistproject.domain.model.TodoItem
import com.example.todolistproject.domain.usecase.AddTodoUseCase
import com.example.todolistproject.domain.usecase.GetTodoUseCase
import com.example.todolistproject.domain.usecase.RemoveTodoUseCase
import com.example.todolistproject.domain.usecase.ToggleTodoUseCase
import com.example.todolistproject.presentation.state.AddTodoState
import com.example.todolistproject.presentation.state.RemoveTodoState
import com.example.todolistproject.presentation.state.TodoListState
import com.example.todolistproject.presentation.state.ToggleTodoState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class TodoListViewModel @Inject constructor(
    private val getTodoUseCase: GetTodoUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val removeTodoUseCase: RemoveTodoUseCase
) : ViewModel() {
    private val _todoList = mutableStateOf(TodoListState())
    val todoList: State<TodoListState> get() = _todoList
    private val _toggleTodo = mutableStateOf(ToggleTodoState())
    val toggleTodo: State<ToggleTodoState> get() = _toggleTodo
    private val _addTodo = mutableStateOf(AddTodoState())
    val addTodo: State<AddTodoState> get() = _addTodo
    private val _removeTodo = mutableStateOf(RemoveTodoState())
    val removeTodo: State<RemoveTodoState> get() = _removeTodo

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
                    _todoList.value = TodoListState(error = it.message.toString().also { Log.e("Todo list loading error", it) })
            }
        }.launchIn(viewModelScope)
    }

    fun toggleTodo(id:Int, onSuccess: ()->Unit){
        toggleTodoUseCase.invoke(id).onEach {
            when(it){
                is UiState.Loading ->
                    _toggleTodo.value = ToggleTodoState(isLoading = true)
                is UiState.Success -> {
                    //updateTodoList()
                    onSuccess()
                    _toggleTodo.value = ToggleTodoState()
                }
                is UiState.Error ->
                    _toggleTodo.value = ToggleTodoState(error = it.message.toString().also { Log.e("Toggle error", it) })
            }
        }.launchIn(viewModelScope)
    }

    fun addTodo(todoItem: TodoItem, onSuccess: ()->Unit){
        addTodoUseCase.invoke(todoItem).onEach {
            when(it){
                is UiState.Loading ->
                    _addTodo.value = AddTodoState(isLoading = true)
                is UiState.Success -> {
                    onSuccess()
                    _addTodo.value = AddTodoState()
                }
                is UiState.Error ->
                    _addTodo.value = AddTodoState(error = it.message.toString().also { Log.e("Add todo error", it) })
            }
        }.launchIn(viewModelScope)
    }

    fun removeTodo(id: Int, onSuccess: ()->Unit){
        removeTodoUseCase.invoke(id).onEach {
            when(it){
                is UiState.Loading ->
                    _removeTodo.value = RemoveTodoState(isLoading = true)
                is UiState.Success -> {
                    onSuccess()
                    _removeTodo.value = RemoveTodoState()
                }
                is UiState.Error ->
                    _removeTodo.value = RemoveTodoState(error = it.message.toString().also { Log.e("Remove todo error", it) })
            }
        }.launchIn(viewModelScope)
    }
}