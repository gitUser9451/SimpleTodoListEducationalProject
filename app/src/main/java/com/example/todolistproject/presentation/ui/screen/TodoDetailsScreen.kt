package com.example.todolistproject.presentation.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.todolistproject.R
import com.example.todolistproject.domain.model.TodoItem
import com.example.todolistproject.presentation.navigation.TodoListScreenNav
import com.example.todolistproject.presentation.state.ErrorMessageSize
import com.example.todolistproject.presentation.ui.component.ErrorMessageComponent
import com.example.todolistproject.presentation.ui.component.TopNavCommonBar

@Composable
fun TodoDetailsScreen(navController: NavHostController, todoItem: TodoItem?){
    Scaffold(
        topBar = {
            TopNavCommonBar { navController.popBackStack() }
        }
    ) { innerPadding ->
        if(todoItem==null) {
            ErrorMessageComponent(stringResource(R.string.load_todo_details_error_text), ErrorMessageSize.Large)
        }
        else{
            Column(
                modifier = Modifier.padding(innerPadding)
            ) {
                Text(text = todoItem.title, style = MaterialTheme.typography.displaySmall, modifier = Modifier.padding(8.dp))
                Text(text = todoItem.description, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(8.dp), color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Normal)
                if(!todoItem.isCompleted) Text(text = stringResource(R.string.todo_not_completed_todo_details_info_text), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
            }
        }

    }
}