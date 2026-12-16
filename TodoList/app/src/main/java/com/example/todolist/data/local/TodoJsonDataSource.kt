package com.example.todolist.data.local

import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import java.io.InputStream

class TodoJsonDataSource(private val openFile: () -> InputStream) {
    fun read(): List<TodoItemDto> =
        openFile().bufferedReader().use { reader ->
            Gson().fromJson(reader, Array<TodoItemDto>::class.java).toList()
        }
}
