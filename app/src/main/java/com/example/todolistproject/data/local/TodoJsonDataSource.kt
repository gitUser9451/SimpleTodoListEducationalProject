package com.example.todolistproject.data.local

import android.content.Context
import android.util.Log
import android.widget.Toast
import com.example.todolistproject.R
import com.example.todolistproject.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class TodoJsonDataSource (private val context: Context) {
    private val gson = Gson()
    private val mainTodosDataFileName = "todos.json"
    private val initialTodosDataFileName = "initial_todos.json"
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
        val todos = getTodos().toMutableList()
        todos.filter { it.id==id }.forEach { i -> with(i){
            todos[id] = TodoItemDto(id, title, description, !isCompleted)
        }}
        saveTodos(todos)
    }
}