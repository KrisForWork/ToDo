package com.example.todo.presentation.ui.screen

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.todo.domain.model.TodoItem
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testTodos = listOf(
        TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    @Test
    fun todoListScreen_displaysAllThreeTasksFromJson() {
        // Arrange
        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = {},
                onTodoChecked = {}
            )
        }

        // Assert - проверяем, что отображаются все 3 заголовка задач
        composeTestRule.onNodeWithText("Купить молоко").assertExists()
        composeTestRule.onNodeWithText("Позвонить маме").assertExists()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertExists()
    }

    @Test
    fun todoListScreen_displaysTaskDescriptions() {
        // Arrange
        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = {},
                onTodoChecked = {}
            )
        }

        // Assert - проверяем описания задач
        composeTestRule.onNodeWithText("2 литра, обезжиренное").assertExists()
        composeTestRule.onNodeWithText("Спросить про выходные").assertExists()
        composeTestRule.onNodeWithText("Clean Architecture + Compose").assertExists()
    }

    @Test
    fun todoListScreen_emptyState_whenNoTasks() {
        // Arrange
        composeTestRule.setContent {
            TodoListScreen(
                todos = emptyList(),
                onTodoClick = {},
                onTodoChecked = {}
            )
        }

        // Assert - проверяем отображение пустого состояния
        composeTestRule.onNodeWithText("Нет задач").assertExists()
    }
}