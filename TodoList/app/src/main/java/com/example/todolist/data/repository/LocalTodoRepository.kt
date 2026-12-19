package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class LocalTodoRepository(
    private val source: TodoJsonDataSource
) : TodoRepository {
    private val mutex = Mutex()
    // Изменения хранятся в памяти. После перезапуска процесса задачи снова загружаются из JSON.
    private var cache: List<TodoItem>? = null

    private suspend fun items(): List<TodoItem> =
        cache ?: withContext(Dispatchers.IO) {
            source.read().map {
                TodoItem(it.id, it.title, it.description, it.isCompleted)
            }
        }.also { cache = it }

    override suspend fun getTodos() = mutex.withLock { items() }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            cache = items().map { task ->
                if (task.id == id) task.copy(isCompleted = !task.isCompleted)
                else task
            }
        }
    }
}
