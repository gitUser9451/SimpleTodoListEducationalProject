package com.example.todolistproject.presentation.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import com.example.todolistproject.presentation.navigation.SettingsScreenNav
import com.example.todolistproject.R
import com.example.todolistproject.presentation.navigation.TodoListScreenNav

@Composable
fun MainScreenBottomBar(navController: NavHostController){
    IconButtonsNavCommonBar(navController, listOf(
        IconButtonsNavCommonBarData(SettingsScreenNav, Icons.Rounded.Settings, stringResource(R.string.settings_main_bottom_bar_button_icon_description)),
        IconButtonsNavCommonBarData(TodoListScreenNav, Icons.Rounded.Checklist, stringResource(R.string.todo_list_main_bottom_bar_button_description))
    ))
}
/*@Composable
fun MainScreenBottomBar(navController: NavHostController){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(
                color = MaterialTheme.colorScheme.primary,
                shape = MaterialTheme.shapes.medium
            )
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        IconButton(onClick = {navController.navigate(SettingsScreenNav)}) {
            Icon(imageVector = Icons.Rounded.Settings, contentDescription = stringResource(R.string.settings_main_bottom_bar_button_description), tint = MaterialTheme.colorScheme.onPrimary)
        }
        IconButton(onClick = {navController.navigate(TodoListScreenNav)}) {
            Icon(imageVector = Icons.Rounded.Checklist, contentDescription = stringResource(R.string.todo_list_main_bottom_bar_button_description), tint = MaterialTheme.colorScheme.onPrimary)
        }
    }
}*/
