package com.example.todo.domain.repository

import com.example.todo.domain.model.TodoItem
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
    fun getTodosFlow(): Flow<List<TodoItem>>
}