package com.example.todolistproject.presentation.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.todolistproject.R
import com.example.todolistproject.presentation.navigation.SettingsScreenNav
import com.example.todolistproject.presentation.navigation.TodoDetailsScreenNav
import com.example.todolistproject.presentation.navigation.TodoListScreenNav
import com.example.todolistproject.presentation.ui.component.ErrorMessageComponent
import com.example.todolistproject.presentation.ui.component.MainScreenBottomBar
import com.example.todolistproject.presentation.ui.viewmodel.TodoListViewModel
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.todolistproject.presentation.state.ErrorMessageSize

@Composable
@Preview(showSystemUi = true)
fun MainScreen(navController: NavHostController = rememberNavController()){
    val todoListViewModel: TodoListViewModel = hiltViewModel(
        checkNotNull(LocalViewModelStoreOwner.current) {
                "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            },
        null
    )
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            MainScreenBottomBar(navController)
        }
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = TodoListScreenNav, modifier = Modifier.padding(innerPadding)){
            composable<TodoListScreenNav>{
                OpenTodoListScreen(todoListViewModel, navController)
            }
            composable<SettingsScreenNav>{
                GeneralSettingsScreen()
            }
            composable<TodoDetailsScreenNav>{ backStackEntry ->
                val todoDetailsScreenNav: TodoDetailsScreenNav = backStackEntry.toRoute()
                val todoList = todoListViewModel.todoList.value
                if(!todoList.isLoading && todoList.data!=null) TodoDetailsScreen(navController, todoList.data.findLast { i -> i.id==todoDetailsScreenNav.id })
            }
        }
    }
}

@Composable
private fun OpenTodoListScreen(todoListViewModel: TodoListViewModel, navController: NavHostController){
    val currentTodoListState = todoListViewModel.todoList.value
    //val currentTodoToggleState = todoListViewModel.toggleTodo.value
    if(currentTodoListState.isLoading){
        LoadingScreen()
    }
    when(val todoList = currentTodoListState.data){
        null -> {
            ErrorMessageComponent(stringResource(R.string.load_todo_list_error_text), ErrorMessageSize.Large) {
                navController.navigate(TodoListScreenNav)
            }
        }
        else -> TodoListScreen(todoList, { _, id ->
            todoListViewModel.toggleTodo(id) {}
        }, { todoItem -> navController.navigate(TodoDetailsScreenNav(todoItem.id)) })
    }
}

/*
private fun tryToggleTodo(currentTodoToggleState: ToggleTodoState, onLoading: ()->Unit){
    if(currentTodoToggleState.isLoading){

    }
    when(val todoList = currentTodoListState.data){
        null -> {
            ErrorMessageComponent(stringResource(R.string.load_todo_list_error_text)) {
                navController.navigate(TodoListScreenNav)
            }
        }
        else -> TodoListScreen(todoList, { _, id ->
            todoListViewModel.toggleTodo(id)
        }, { todoItem -> navController.navigate(TodoDetailsScreenNav(todoItem)) })
    }
}*/
