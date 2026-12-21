package com.example.todolistproject.presentation.ui.screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.example.todolistproject.domain.model.TodoItem

@Composable
fun TodoListScreen(todos:List<TodoItem>){
    Scaffold(

    ) { innerPadding ->
        LazyColumn(
            
        ) {

        }
    }
}