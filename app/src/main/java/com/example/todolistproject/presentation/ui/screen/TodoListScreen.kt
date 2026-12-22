package com.example.todolistproject.presentation.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.todolistproject.R
import com.example.todolistproject.domain.model.TodoItem
import com.example.todolistproject.presentation.ui.component.CommonTodoCard

@Composable
fun TodoListScreen(todos:List<TodoItem>, onToggleChanged: (Boolean, Int) -> Unit, onTodoSelected: (TodoItem) -> Unit, onTodoRemove: (TodoItem) -> Unit, onTodoAdd: (TodoItem) -> Unit){
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {

            }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Text(text = stringResource(R.string.todo_list_screen_header_text), style = MaterialTheme.typography.displayMedium, modifier = Modifier.padding(vertical = 16.dp))
            LazyColumn {
                items(items = todos.reversed()) { todoItem ->
                    CommonTodoCard(todoItem, { newState ->
                        onToggleChanged(newState, todoItem.id)
                    }, { onTodoSelected(todoItem) }, { onTodoRemove(todoItem) })
                }
            }
        }
    }
}