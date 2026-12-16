package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface TodoState {
    data object Loading : TodoState
    data object Error : TodoState
    data class Ready(val items: List<TodoItem>) : TodoState
}

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    private val state = MutableStateFlow<TodoState>(TodoState.Loading)
    val uiState = state.asStateFlow()

    init { refresh() }

    fun refresh(toggleId: Int? = null) {
        viewModelScope.launch {
            try {
                if (toggleId != null) toggleTodo(toggleId)
                state.value = TodoState.Ready(getTodos())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                state.value = TodoState.Error
            }
        }
    }
}
