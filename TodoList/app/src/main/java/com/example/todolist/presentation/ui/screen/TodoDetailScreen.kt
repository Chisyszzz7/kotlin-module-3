package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(task: TodoItem?, back: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)) {
        TextButton(onClick = back) { Text("Назад") }
        Text(task?.title ?: "Задача не найдена",
            style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        if (task != null) {
            Surface(shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.primaryContainer) {
                Text(if (task.isCompleted) "Выполнено" else "В работе",
                    Modifier.padding(16.dp, 8.dp))
            }
            Text(task.description, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
