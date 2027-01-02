package ozu.puzzle

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test
import ozu.puzzle.feature.game.R as GameR
import ozu.puzzle.feature.home.R as HomeR

class MainActivityTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun appOpensOnHomeScreen() {
        composeRule.onNodeWithText(text(HomeR.string.home_title)).assertIsDisplayed()
    }

    @Test
    fun playOpensTheBoardAndTheArrowLeadsBack() {
        openBoard()

        composeRule.onNodeWithContentDescription(text(GameR.string.game_back)).performClick()

        composeRule.onNodeWithText(text(HomeR.string.home_play)).assertIsDisplayed()
    }

    @Test
    fun systemBackLeadsToTheHomeScreen() {
        openBoard()

        composeRule.runOnUiThread { composeRule.activity.onBackPressedDispatcher.onBackPressed() }

        composeRule.onNodeWithText(text(HomeR.string.home_play)).assertIsDisplayed()
    }

    @Test
    fun boardStaysOpenAfterRotation() {
        openBoard()

        composeRule.activityRule.scenario.recreate()

        composeRule.onNodeWithContentDescription(text(GameR.string.game_picture_mountain_lake)).assertIsDisplayed()
    }

    private fun openBoard() {
        composeRule.onNodeWithText(text(HomeR.string.home_play)).performClick()
        val board = hasContentDescription(text(GameR.string.game_picture_mountain_lake))
        // Emulators in CI are slow.
        composeRule.waitUntil(30_000) { composeRule.onAllNodes(board).fetchSemanticsNodes().isNotEmpty() }
    }

    private fun text(id: Int) = composeRule.activity.getString(id)
}
