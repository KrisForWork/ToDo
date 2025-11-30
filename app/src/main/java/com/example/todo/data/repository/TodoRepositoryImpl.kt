package com.example.todo.data.repository

import com.example.todo.data.local.TodoDao
import com.example.todo.data.local.TodoEntity
import com.example.todo.data.local.TodoJsonDataSource
import com.example.todo.data.model.TodoItemDto
import com.example.todo.domain.model.TodoItem
import com.example.todo.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TodoRepositoryImpl @Inject constructor(
    private val dataSource: TodoJsonDataSource,
    private val todoDao: TodoDao
) : TodoRepository {

    override suspend fun getTodos(): List<TodoItem> {
        // Получаем данные из БД
        val dbTodos = todoDao.getTodos().first()

        // Если БД пустая, загружаем из JSON и сохраняем в БД
        if (dbTodos.isEmpty()) {
            val jsonTodos = dataSource.getTodos()
            val entities = jsonTodos.map { dto -> dto.toEntity() }
            todoDao.insertTodos(entities)
            return jsonTodos.map { dto -> dto.toDomain() }
        }

        return dbTodos.map { entity -> entity.toDomain() }
    }

    override suspend fun toggleTodo(id: Int) {
        // Получаем текущую задачу
        val todos = todoDao.getTodos().first()
        val todo = todos.find { entity -> entity.id == id }
        todo?.let { entity ->
            todoDao.updateTodoStatus(id, !entity.isCompleted)
        }
    }

    override fun getTodosFlow(): Flow<List<TodoItem>> {
        return todoDao.getTodos().map { entities ->
            entities.map { entity -> entity.toDomain() }
        }
    }

    private fun TodoItemDto.toDomain(): TodoItem = TodoItem(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted
    )

    private fun TodoItemDto.toEntity(): TodoEntity = TodoEntity(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted
    )

    private fun TodoEntity.toDomain(): TodoItem = TodoItem(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted
    )
}