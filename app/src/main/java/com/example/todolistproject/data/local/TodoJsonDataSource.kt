package com.example.todolistproject.data.local

import android.content.Context
import android.util.Log
import android.widget.Toast
import com.example.todolistproject.R
import com.example.todolistproject.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject

class TodoJsonDataSource @Inject constructor(@ApplicationContext private val context: Context) {
    private val gson = Gson()
    private val mainTodosDataFileName = "todos.json"
    private val initialTodosDataFileName = "json/initial_todos.json"
    private val jsonData = File(context.filesDir, mainTodosDataFileName)

    private fun checkJsonDataExists(){
        if(!jsonData.exists()){
            context.assets.open(initialTodosDataFileName).use { inputStream ->
                jsonData.outputStream().use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
            }
        }
    }
    suspend fun getTodos(): List<TodoItemDto> = withContext(Dispatchers.IO) {
        checkJsonDataExists()
        val json = jsonData.readText()
        val type = object : TypeToken<List<TodoItemDto>>() {}.type

        if(json.isBlank()) return@withContext emptyList()

        return@withContext gson.fromJson(json, type)
        /*return@withContext try {
            gson.fromJson(json, type)
        } catch (e: JsonSyntaxException){
            Log.e("Todos json corrupted", null, e)
            Toast.makeText(context, R.string.todos_json_corrupted_error_display_text, Toast.LENGTH_SHORT).show()
            emptyList()
        }*/
    }
    suspend fun saveTodos(items: List<TodoItemDto>) = withContext(Dispatchers.IO) {
        checkJsonDataExists()
        jsonData.writeText(gson.toJson(items))
    }

    suspend fun toggleTodo(id:Int) {
        checkJsonDataExists()
        val todos = getTodos().associateBy { it.id }.toMutableMap()
        //if(!todos.containsKey(id)) throw IllegalArgumentException()
        todos[id] = with(todos.getValue(id)){
            TodoItemDto(id, title , description, !isCompleted)
        }
        saveTodos(todos.values.toList())
    }

    suspend fun addTodo(todoItemDto: TodoItemDto) {
        checkJsonDataExists()
        saveTodos(getTodos().toMutableList().also { it.add(todoItemDto) })
    }

    suspend fun removeTodo(id:Int) {
        checkJsonDataExists()
        val todos = getTodos().associateBy { it.id }.toMutableMap()
        todos.remove(id)
        saveTodos(todos.values.toList())
    }
}