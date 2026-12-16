package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.LocalTodoRepository
import com.example.todolist.domain.usecase.*
import com.example.todolist.navigation.TodoNavigation
import com.example.todolist.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val files = applicationContext.assets
        setContent {
            val model = viewModel<TodoViewModel> {
                val source = TodoJsonDataSource { files.open("todos.json") }
                val repository = LocalTodoRepository(source)
                TodoViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
            }
            MaterialTheme(colorScheme = lightColorScheme(
                primary = Color(0xFF176B58),
                primaryContainer = Color(0xFFCCF3E2),
                onPrimaryContainer = Color(0xFF103D35),
                surface = Color(0xFFF4F7F5),
                onSurface = Color(0xFF122C26)
            )) { TodoNavigation(model) }
        }
    }
}
