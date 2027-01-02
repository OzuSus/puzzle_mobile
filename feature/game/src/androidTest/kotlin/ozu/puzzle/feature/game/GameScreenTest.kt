package ozu.puzzle.feature.game

import android.app.Application
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class GameScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun boardAppearsWithAllPiecesLoose() {
        val viewModel = GameViewModel(context.applicationContext as Application)
        composeRule.setContent { GameScreen(viewModel.uiState, onStart = viewModel::start, onBack = {}) }

        composeRule.waitUntil(LOADING_TIMEOUT) { viewModel.uiState is GameUiState.Playing }

        val picture = context.getString(R.string.game_picture_mountain_lake)
        composeRule.onNodeWithContentDescription(picture).assertIsDisplayed()
        assertEquals(24, (viewModel.uiState as GameUiState.Playing).puzzle.groups.size)
    }

    @Test
    fun startingAgainKeepsTheGame() {
        val viewModel = GameViewModel(context.applicationContext as Application)
        composeRule.runOnUiThread { viewModel.start(0.5f) }
        composeRule.waitUntil(LOADING_TIMEOUT) { viewModel.uiState is GameUiState.Playing }
        val game = viewModel.uiState

        composeRule.runOnUiThread { viewModel.start(2f) }

        assertSame(game, viewModel.uiState)
    }

    @Test
    fun errorOffersToTryAgain() {
        var starts = 0
        composeRule.setContent { GameScreen(GameUiState.Error, onStart = { starts++ }, onBack = {}) }
        composeRule.onNodeWithText(context.getString(R.string.game_load_error)).assertIsDisplayed()
        val before = composeRule.runOnIdle { starts }

        composeRule.onNodeWithText(context.getString(R.string.game_retry)).performClick()

        composeRule.runOnIdle { assertEquals(before + 1, starts) }
    }

    @Test
    fun backArrowLeavesTheGame() {
        var left = false
        composeRule.setContent { GameScreen(GameUiState.Loading, onStart = {}, onBack = { left = true }) }

        composeRule.onNodeWithContentDescription(context.getString(R.string.game_back)).performClick()

        composeRule.runOnIdle { assertTrue(left) }
    }

    private companion object {
        /** Emulators in CI are slow. */
        const val LOADING_TIMEOUT = 30_000L
    }
}
