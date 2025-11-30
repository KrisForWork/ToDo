package com.example.todo.domain.usecase

import com.example.todo.domain.model.TodoItem
import com.example.todo.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(): List<TodoItem> = repository.getTodos()
}