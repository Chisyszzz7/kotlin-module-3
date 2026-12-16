package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    private fun awaitList() {
        ui.waitUntil(10000) {
            ui.onAllNodesWithText("Мои задачи").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test fun showsThreeTitles() {
        awaitList()
        listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android")
            .forEach { ui.onNodeWithText(it).performScrollTo().assertIsDisplayed() }
    }

    @Test fun checkboxUpdatesStatus() {
        awaitList()
        val box = ui.onNodeWithTag("check-1")
        box.assertIsOff().performClick().assertIsOn()
        ui.onNodeWithText("Выполнено 2 из 3").assertIsDisplayed()
        ui.onNodeWithText("Купить молоко").performClick()
        ui.onNodeWithText("Выполнено").assertIsDisplayed()
    }

    @Test fun opensDetailsAndReturns() {
        awaitList()
        ui.onNodeWithText("Позвонить маме").performClick()
        ui.onNodeWithText("Обсудить планы на выходные.").assertIsDisplayed()
        ui.onNodeWithText("Назад").performClick()
        ui.onNodeWithText("Мои задачи").assertIsDisplayed()
    }
}
