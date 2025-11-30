package com.example.todo.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo.domain.model.TodoItem
import com.example.todo.domain.usecase.GetTodosUseCase
import com.example.todo.domain.usecase.ToggleTodoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoViewModel @Inject constructor(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())
    val todos: StateFlow<List<TodoItem>> = _todos.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadTodos()
        observeTodos()
    }

    private fun observeTodos() {
        viewModelScope.launch {
            // Наблюдаем за изменениями в БД
            // Для этого нужно обновить UseCase и Repository
            // Пока оставим как есть, будет обновляться при каждом изменении
        }
    }

    fun loadTodos() {
        viewModelScope.launch {
            _isLoading.value = true
            _todos.value = getTodosUseCase()
            _isLoading.value = false
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
            // Перезагружаем данные после изменения
            loadTodos()
        }
    }
}