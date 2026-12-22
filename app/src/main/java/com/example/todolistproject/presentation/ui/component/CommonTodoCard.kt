package com.example.todolistproject.presentation.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.todolistproject.R
import com.example.todolistproject.domain.model.TodoItem

@Composable
fun CommonTodoCard(todoItem: TodoItem, onToggleChanged: (Boolean) -> Unit, onShowDetails: () -> Unit, onRemove: () -> Unit){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                MaterialTheme.shapes.medium
            )
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = todoItem.isCompleted, onCheckedChange = onToggleChanged)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .clickable { onShowDetails() },
            verticalArrangement = Arrangement.SpaceEvenly,
        ) {
            Text(text = todoItem.title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
            Text(text = todoItem.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Normal)
        }
        IconButton(onClick = onRemove) {
            Icon(imageVector = Icons.Rounded.Remove, contentDescription = stringResource(R.string.remove_todo_card_button_icon_description), tint = MaterialTheme.colorScheme.onPrimaryContainer)
        }
    }
}