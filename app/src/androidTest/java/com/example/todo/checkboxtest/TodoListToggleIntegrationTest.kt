package com.example.todo.checkboxtest

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.todo.domain.model.TodoItem
import com.example.todo.presentation.ui.screen.TodoListScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoListToggleIntegrationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val initialTodos = listOf(
        TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    @Test
    fun toggleCallsCallbackWithCorrectTask() {
        // Arrange
        var toggledTodo: TodoItem? = null

        composeTestRule.setContent {
            TodoListScreen(
                todos = initialTodos,
                onTodoClick = {},
                onTodoChecked = { todo -> toggledTodo = todo }
            )
        }

        // Act - переключаем первую задачу
        composeTestRule.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true).performClick()

        // Assert - проверяем что колбэк вызван с правильной задачей
        assert(toggledTodo != null)
        assert(toggledTodo?.id == 1)
        assert(toggledTodo?.title == "Купить молоко")
    }

    @Test
    fun toggleMultipleTasksCallsCallbackMultipleTimes() {
        // Arrange
        val toggledIds = mutableListOf<Int>()

        composeTestRule.setContent {
            TodoListScreen(
                todos = initialTodos,
                onTodoClick = {},
                onTodoChecked = { todo -> toggledIds.add(todo.id) }
            )
        }

        // Act - переключаем несколько задач
        composeTestRule.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithTag("todo_checkbox_3", useUnmergedTree = true).performClick()

        // Assert - проверяем что колбэк вызван для обеих задач
        assert(toggledIds.size == 2)
        assert(toggledIds.contains(1))
        assert(toggledIds.contains(3))
    }

    @Test
    fun toggleOnlyAffectsClickedTask() {
        // Arrange
        val toggledTodos = mutableListOf<TodoItem>()

        composeTestRule.setContent {
            TodoListScreen(
                todos = initialTodos,
                onTodoClick = {},
                onTodoChecked = { todo -> toggledTodos.add(todo) }
            )
        }

        // Act - переключаем только одну задачу
        composeTestRule.onNodeWithTag("todo_checkbox_2", useUnmergedTree = true).performClick()

        // Assert - только одна задача была переключена
        assert(toggledTodos.size == 1)
        assert(toggledTodos[0].id == 2)
        assert(toggledTodos[0].title == "Позвонить маме")
    }
}