package com.example.todolistproject.presentation.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.todolistproject.R
import com.example.todolistproject.domain.model.TodoItem

@Composable
fun CreateTodoDialog(
    onDismiss: () -> Unit,
    onCreateTodo: (TodoItem) -> Unit
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        tonalElevation = 6.dp,
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .padding(16.dp)
    ) {
        Scaffold(
            modifier = Modifier.padding(8.dp),
            topBar = {
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Rounded.Close, contentDescription = stringResource(
                            R.string.exit_create_todo_dialog_button_icon_description
                        ), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(stringResource(R.string.create_todo_dialog_header_text), style = MaterialTheme.typography.titleMedium)
                }
            },
            bottomBar = {
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(onClick = { onCreateTodo(TODO("Create VM and menu with todo params")) }) {
                        Icon(imageVector = Icons.Rounded.Close, contentDescription = stringResource(
                            R.string.exit_create_todo_dialog_button_icon_description
                        ), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        ) { innerPadding ->
            Column(modifier = Modifier
                .padding(innerPadding)
                .padding(8.dp)) {

            }
        }
    }
}