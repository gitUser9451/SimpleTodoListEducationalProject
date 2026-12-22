package com.example.todolistproject.presentation.navigation

import com.example.todolistproject.domain.model.TodoItem
import kotlinx.serialization.Serializable

@Serializable
object SettingsScreenNav

@Serializable
object TodoListScreenNav

@Serializable
data class TodoDetailsScreenNav(val id:Int)