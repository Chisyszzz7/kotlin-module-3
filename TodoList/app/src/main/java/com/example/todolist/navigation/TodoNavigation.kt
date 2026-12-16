package com.example.todolist.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.*
import com.example.todolist.presentation.viewmodel.*

@Composable
fun TodoNavigation(model: TodoViewModel) {
    val nav = rememberNavController()
    val state by model.uiState.collectAsStateWithLifecycle()
    Surface(Modifier.fillMaxSize()) {
        Box(Modifier.safeDrawingPadding(), contentAlignment = Alignment.Center) {
            when (val current = state) {
                TodoState.Loading -> CircularProgressIndicator()
                TodoState.Error -> Button(onClick = { model.refresh() }) {
                    Text("Повторить загрузку")
                }
                is TodoState.Ready -> NavHost(nav, startDestination = "list") {
                    composable("list") {
                        TodoListScreen(current.items, { model.refresh(it) }) {
                            nav.navigate("detail/$it") { launchSingleTop = true }
                        }
                    }
                    composable("detail/{id}", arguments = listOf(
                        navArgument("id") { type = NavType.IntType }
                    )) { entry ->
                        val id = entry.arguments?.getInt("id")
                        TodoDetailScreen(current.items.find { it.id == id }) {
                            nav.popBackStack()
                        }
                    }
                }
            }
        }
    }
}
