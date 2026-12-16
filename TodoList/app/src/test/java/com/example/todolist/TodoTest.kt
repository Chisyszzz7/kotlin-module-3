package com.example.todolist

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.LocalTodoRepository
import com.example.todolist.domain.usecase.*
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class TodoTest {
    private val source = TodoJsonDataSource {
        requireNotNull(javaClass.getResourceAsStream("/todos.json"))
    }
    private val repository = LocalTodoRepository(source)
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test fun returnsThreeTasks() = runBlocking {
        assertEquals(listOf(1, 2, 3), getTodos().map { it.id })
    }

    @Test fun togglesOnlySelectedTask() = runBlocking {
        val before = getTodos()
        val first = before.first()
        toggleTodo(first.id)
        val after = getTodos()
        assertEquals(!first.isCompleted, after.first().isCompleted)
        assertEquals(before.drop(1), after.drop(1))
        toggleTodo(first.id)
        assertEquals(before, getTodos())
    }
}
