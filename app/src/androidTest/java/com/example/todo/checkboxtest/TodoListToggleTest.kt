package com.example.todo.checkboxtest

import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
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
class TodoListToggleTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testTodos = listOf(
        TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    @Test
    fun checkbox_togglesFromFalseToTrue() {
        // Arrange
        var toggledTodo: TodoItem? = null

        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = {},
                onTodoChecked = { todo -> toggledTodo = todo }
            )
        }

        // Assert - начальное состояние (чекбокс выключен)
        composeTestRule.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true).assertIsOff()

        // Act - кликаем на чекбокс
        composeTestRule.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true).performClick()

        // Assert - проверяем что колбэк вызван с правильной задачей
        assert(toggledTodo != null)
        assert(toggledTodo?.id == 1)
        assert(toggledTodo?.title == "Купить молоко")
    }

    @Test
    fun checkbox_togglesFromTrueToFalse() {
        // Arrange
        var toggledTodo: TodoItem? = null

        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = {},
                onTodoChecked = { todo -> toggledTodo = todo }
            )
        }

        // Assert - начальное состояние (чекбокс включен для задачи 2)
        composeTestRule.onNodeWithTag("todo_checkbox_2", useUnmergedTree = true).assertIsOn()

        // Act - кликаем на чекбокс
        composeTestRule.onNodeWithTag("todo_checkbox_2", useUnmergedTree = true).performClick()

        // Assert - проверяем что колбэк вызван с правильной задачей
        assert(toggledTodo != null)
        assert(toggledTodo?.id == 2)
        assert(toggledTodo?.title == "Позвонить маме")
    }

    @Test
    fun checkbox_toggleOnlyAffectsOneTask() {
        // Arrange
        val toggledTodos = mutableListOf<TodoItem>()

        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = {},
                onTodoChecked = { todo -> toggledTodos.add(todo) }
            )
        }

        // Act - кликаем на чекбокс первой задачи
        composeTestRule.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true).performClick()

        // Assert - только одна задача была переключена
        assert(toggledTodos.size == 1)
        assert(toggledTodos[0].id == 1)
    }

    @Test
    fun multipleCheckboxTogglesWorkCorrectly() {
        // Arrange
        val toggledTodos = mutableListOf<TodoItem>()

        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = {},
                onTodoChecked = { todo -> toggledTodos.add(todo) }
            )
        }

        // Act - кликаем на несколько чекбоксов
        composeTestRule.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithTag("todo_checkbox_3", useUnmergedTree = true).performClick()

        // Assert - обе задачи были переключены
        assert(toggledTodos.size == 2)
        assert(toggledTodos.any { it.id == 1 })
        assert(toggledTodos.any { it.id == 3 })
    }
}