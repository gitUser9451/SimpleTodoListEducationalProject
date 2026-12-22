package com.example.todolistproject.presentation.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun IconButtonsNavCommonBar(navController: NavHostController, data:List<IconButtonsNavCommonBarData>){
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
        for ((route, imageVector, iconDescription) in data){
            IconButton(onClick = {navController.navigate(route)}, modifier = Modifier.fillMaxWidth().weight(1f)) {
                Icon(imageVector = imageVector, contentDescription = iconDescription, tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    }
}

data class IconButtonsNavCommonBarData(val route: Any, val imageVector: ImageVector, val iconDescription: String? = null)