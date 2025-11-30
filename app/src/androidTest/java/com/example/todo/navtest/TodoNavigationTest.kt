package com.example.todo.navtest

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.todo.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SimpleNavigationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun navigation_fromListToDetailAndBack_shouldWorkCorrectly() {
        // Ждем загрузки списка
        composeTestRule.waitUntil(10000) {
            composeTestRule.onAllNodesWithTag("todo_item_1", true).fetchSemanticsNodes().isNotEmpty()
        }

        // Нажимаем на элемент списка
        composeTestRule.onNodeWithTag("todo_item_1").performClick()

        // Проверяем переход к деталям
        composeTestRule.onNodeWithTag("todo_title_1").assertExists()

        // Возвращаемся назад
        composeTestRule.onNodeWithContentDescription("Назад").performClick()

        // Проверяем возврат к списку
        composeTestRule.waitUntil(5000) {
            composeTestRule.onAllNodesWithTag("todo_item_1", true).fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithTag("todo_item_1").assertExists()
    }
}