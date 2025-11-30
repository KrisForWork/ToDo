package com.example.todo.uitest

import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.todo.domain.model.TodoItem
import com.example.todo.presentation.ui.screen.TodoListScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoListScreenDetailedTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testTodos = listOf(
        TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    @Test
    fun todoListScreen_displaysExactlyThreeTodoItems() {
        // Arrange
        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = {},
                onTodoChecked = {}
            )
        }

        // Assert - проверяем, что есть 3 элемента с testTag (используем useUnmergedTree)
        composeTestRule.onNodeWithTag("todo_item_1", useUnmergedTree = true).assertExists().assertIsDisplayed()
        composeTestRule.onNodeWithTag("todo_item_2", useUnmergedTree = true).assertExists().assertIsDisplayed()
        composeTestRule.onNodeWithTag("todo_item_3", useUnmergedTree = true).assertExists().assertIsDisplayed()
    }

    @Test
    fun todoListScreen_displaysCorrectTaskTitles() {
        // Arrange
        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = {},
                onTodoChecked = {}
            )
        }

        // Assert - проверяем заголовки через testTags с useUnmergedTree
        composeTestRule.onNodeWithTag("todo_title_1", useUnmergedTree = true)
            .assert(hasText("Купить молоко"))
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("todo_title_2", useUnmergedTree = true)
            .assert(hasText("Позвонить маме"))
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("todo_title_3", useUnmergedTree = true)
            .assert(hasText("Сделать ДЗ по Android"))
            .assertIsDisplayed()
    }

    @Test
    fun todoListScreen_displaysCorrectTaskDescriptions() {
        // Arrange
        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = {},
                onTodoChecked = {}
            )
        }

        // Assert - проверяем описания с useUnmergedTree
        composeTestRule.onNodeWithTag("todo_description_1", useUnmergedTree = true)
            .assert(hasText("2 литра, обезжиренное"))
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("todo_description_2", useUnmergedTree = true)
            .assert(hasText("Спросить про выходные"))
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("todo_description_3", useUnmergedTree = true)
            .assert(hasText("Clean Architecture + Compose"))
            .assertIsDisplayed()
    }

    @Test
    fun todoListScreen_navigationWorks() {
        // Arrange
        var clickedTodo: TodoItem? = null

        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = { todo -> clickedTodo = todo },
                onTodoChecked = {}
            )
        }

        // Act - кликаем на первую задачу по testTag с useUnmergedTree
        composeTestRule.onNodeWithTag("todo_item_1", useUnmergedTree = true).performClick()

        // Assert - проверяем, что колбэк вызван с правильной задачей
        assert(clickedTodo != null)
        assert(clickedTodo?.id == 1)
        assert(clickedTodo?.title == "Купить молоко")
    }

    @Test
    fun todoListScreen_checkboxTogglesWork() {
        // Arrange
        var toggledTodo: TodoItem? = null

        composeTestRule.setContent {
            TodoListScreen(
                todos = testTodos,
                onTodoClick = {},
                onTodoChecked = { todo -> toggledTodo = todo }
            )
        }

        // Act - кликаем на чекбокс первой задачи
        composeTestRule.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true).performClick()

        // Assert - проверяем, что колбэк вызван с правильной задачей
        assert(toggledTodo != null)
        assert(toggledTodo?.id == 1)
        assert(toggledTodo?.title == "Купить молоко")
    }
}