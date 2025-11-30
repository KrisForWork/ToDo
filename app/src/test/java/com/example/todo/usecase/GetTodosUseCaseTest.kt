package com.example.todo.usecase

import com.example.todo.domain.model.TodoItem
import com.example.todo.domain.repository.TodoRepository
import com.example.todo.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

@ExperimentalCoroutinesApi
class GetTodosUseCaseTest {

    private lateinit var getTodosUseCase: GetTodosUseCase
    private lateinit var mockRepository: TodoRepository

    @Before
    fun setUp() {
        mockRepository = mock(TodoRepository::class.java)
        getTodosUseCase = GetTodosUseCase(mockRepository)
    }

    @Test
    fun `getTodosUseCase returns 3 tasks`() = runTest {
        // Arrange (Подготовка)
        val expectedTasks = listOf(
            TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
            TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
            TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
        )

        `when`(mockRepository.getTodos()).thenReturn(expectedTasks)

        // Act (Действие)
        val result = getTodosUseCase()

        // Assert (Проверка)
        assertEquals(3, result.size)
        assertEquals(expectedTasks, result)
    }

    @Test
    fun `getTodosUseCase returns empty list when no tasks`() = runTest {
        // Arrange
        `when`(mockRepository.getTodos()).thenReturn(emptyList())

        // Act
        val result = getTodosUseCase()

        // Assert
        assertEquals(0, result.size)
        assert(result.isEmpty())
    }

    @Test
    fun `getTodosUseCase returns correct task data`() = runTest {
        // Arrange
        val expectedTasks = listOf(
            TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false)
        )

        `when`(mockRepository.getTodos()).thenReturn(expectedTasks)

        // Act
        val result = getTodosUseCase()

        // Assert
        assertEquals(1, result.size)
        assertEquals("Купить молоко", result[0].title)
        assertEquals("2 литра, обезжиренное", result[0].description)
        assertEquals(false, result[0].isCompleted)
    }
}