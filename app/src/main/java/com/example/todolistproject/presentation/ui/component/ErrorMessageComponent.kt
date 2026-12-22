package com.example.todolistproject.presentation.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.todolistproject.R
import com.example.todolistproject.presentation.state.ErrorMessageSize

@Composable
fun ErrorMessageComponent(errorText: String, size: ErrorMessageSize = ErrorMessageSize.Medium, onRepeatAction: (() -> Unit)? = null){
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = stringResource(R.string.general_error_title_text), style = size.headerTextStyle(MaterialTheme.typography), color = MaterialTheme.colorScheme.error)
        Text(text = errorText, style = size.bodyTextStyle(MaterialTheme.typography))
        Spacer(modifier = Modifier.height(32.dp))
        if (onRepeatAction != null) {
            Button(onClick = onRepeatAction) {
                Text(text = stringResource(R.string.after_error_try_again_button_text), style = size.bodyTextStyle(MaterialTheme.typography))
            }
        }
    }
}