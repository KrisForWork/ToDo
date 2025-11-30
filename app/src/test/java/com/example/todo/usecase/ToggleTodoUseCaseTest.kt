package com.example.todo.usecase

import com.example.todo.domain.repository.TodoRepository
import com.example.todo.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify

@ExperimentalCoroutinesApi
class ToggleTodoUseCaseTest {

    private lateinit var toggleTodoUseCase: ToggleTodoUseCase
    private lateinit var mockRepository: TodoRepository

    @Before
    fun setUp() {
        mockRepository = mock(TodoRepository::class.java)
        toggleTodoUseCase = ToggleTodoUseCase(mockRepository)
    }

    @Test
    fun `toggleTodoUseCase calls repository toggleTodo with correct id`() = runTest {
        // Arrange
        val taskId = 1

        // Act
        toggleTodoUseCase(taskId)

        // Assert
        verify(mockRepository).toggleTodo(taskId)
    }

    @Test
    fun `toggleTodoUseCase toggles completed task to not completed`() = runTest {
        // Arrange
        val taskId = 2

        // Act
        toggleTodoUseCase(taskId)

        // Assert
        verify(mockRepository).toggleTodo(taskId)
    }

    @Test
    fun `toggleTodoUseCase toggles different task ids`() = runTest {
        // Arrange
        val taskId1 = 1
        val taskId2 = 3

        // Act
        toggleTodoUseCase(taskId1)
        toggleTodoUseCase(taskId2)

        // Assert
        verify(mockRepository).toggleTodo(taskId1)
        verify(mockRepository).toggleTodo(taskId2)
    }
}