package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.component.TodoCard

@Composable
fun TodoListScreen(tasks: List<TodoItem>, toggle: (Int) -> Unit, open: (Int) -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Мои задачи", style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold)
            val done = tasks.count { it.isCompleted }
            Text("Выполнено $done из ${tasks.size}", Modifier.padding(vertical = 12.dp),
                color = MaterialTheme.colorScheme.primary)
            LinearProgressIndicator(
                progress = { done.toFloat() / tasks.size.coerceAtLeast(1) },
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                trackColor = MaterialTheme.colorScheme.primaryContainer
            )
        }
        items(tasks, key = { it.id }) { TodoCard(it, toggle, open) }
    }
}
