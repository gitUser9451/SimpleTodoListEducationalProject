package com.example.todolistproject.presentation.ui.component

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.todolistproject.R

@Composable
fun TopNavCommonBar(onExit: () -> Unit){
    Row {
        IconButton(onClick = onExit) {
            Icon(imageVector = Icons.Rounded.ArrowBackIosNew, contentDescription = stringResource(R.string.exit_top_bar_button_icon_description), tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}