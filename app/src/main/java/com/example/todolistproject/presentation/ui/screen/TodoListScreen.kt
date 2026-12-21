package com.example.todolistproject.presentation.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.todolistproject.domain.model.TodoItem
import com.example.todolistproject.presentation.ui.component.CommonTodoCard

@Composable
fun TodoListScreen(modifier: Modifier, todos:List<TodoItem>, onToggleChanged: (Boolean, Int) -> Unit){
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {TODO("Create todo item addition realisation")}) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End,
        modifier = modifier
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) {
            items(items = todos) { todoItem ->
                CommonTodoCard(todoItem) { newState ->
                    onToggleChanged(newState, todoItem.id)
                }
            }
        }
    }
}