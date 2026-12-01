package ru.composecourse.woof

import android.os.Build
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.junit4.accessibility.enableAccessibilityChecks
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test

class WoofAccessibilityTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun dogDetailsButtonAnnouncesExpandedAndCollapsedStates() {
        assumeTrue(Build.VERSION.SDK_INT >= 34)
        compose.enableAccessibilityChecks()
        compose.onNodeWithText("Подробнее · Кода")
            .assertHasClickAction()
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Карточка свёрнута"))
            .performClick()
        compose.onNodeWithText("Любит угощения на террасе.").assertExists()
        compose.onNodeWithText("Свернуть · Кода")
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Карточка раскрыта"))
            .performClick()
        compose.onNodeWithText("Любит угощения на террасе.").assertDoesNotExist()
    }
}
