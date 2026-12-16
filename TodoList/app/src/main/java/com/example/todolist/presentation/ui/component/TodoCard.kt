package com.example.todolist.presentation.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoCard(task: TodoItem, toggle: (Int) -> Unit, open: (Int) -> Unit) {
    Card(onClick = { open(task.id) },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.fillMaxWidth().padding(10.dp, 16.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Checkbox(task.isCompleted, { toggle(task.id) },
                Modifier.testTag("check-${task.id}"))
            Text(task.title, Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium,
                textDecoration = if (task.isCompleted) TextDecoration.LineThrough else null)
            Text("›", Modifier.padding(horizontal = 10.dp),
                style = MaterialTheme.typography.headlineSmall)
        }
    }
}
