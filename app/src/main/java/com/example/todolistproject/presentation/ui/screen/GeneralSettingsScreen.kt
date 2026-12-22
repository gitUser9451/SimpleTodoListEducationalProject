package com.example.todolistproject.presentation.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.todolistproject.R

@Composable
fun GeneralSettingsScreen(){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = stringResource(R.string.settings_screen_header_text), style = MaterialTheme.typography.displayMedium, modifier = Modifier.padding(vertical = 16.dp))
        // TODO: implement settings via preferences (in data layer)
    }
}