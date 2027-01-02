package ozu.puzzle.feature.game

import android.app.Application
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.pinch
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import ozu.puzzle.core.engine.Point

class GameScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun boardAppearsWithAllPiecesLoose() {
        val viewModel = GameViewModel(context.applicationContext as Application)
        composeRule.setContent {
            GameScreen(viewModel.uiState, onStart = viewModel::start, onRelease = viewModel::release, onBack = {})
        }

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
    fun pieceDraggedToItsNeighbourJoins() {
        val viewModel = GameViewModel(context.applicationContext as Application)
        composeRule.setContent {
            GameScreen(viewModel.uiState, onStart = {
                viewModel.start(it, seed = 1)
            }, onRelease = viewModel::release, onBack = {})
        }
        composeRule.waitUntil(LOADING_TIMEOUT) { viewModel.uiState is GameUiState.Playing }
        val puzzle = (viewModel.uiState as GameUiState.Playing).puzzle

        // The middle of a piece always belongs to it, so the touch cannot miss.
        val board = composeRule.onNodeWithContentDescription(context.getString(R.string.game_picture_mountain_lake))
        board.performTouchInput {
            val camera = CameraLimits(puzzle.board, Size(width.toFloat(), height.toFloat()), maxScale = 1f).wholeBoard
            val middle = puzzle.positionOf(0) + Point(puzzle.layout.pieceWidth / 2, puzzle.layout.pieceHeight / 2)
            val distance = puzzle.groupOf(1).offset - puzzle.groupOf(0).offset + Point(4f, -4f)
            down(Offset(middle.x, middle.y) * camera.scale + camera.offset)
            repeat(10) { moveBy(Offset(distance.x, distance.y) * camera.scale / 10f) }
            up()
        }
        composeRule.waitForIdle()

        val joined = (viewModel.uiState as GameUiState.Playing).puzzle
        assertEquals(setOf(0, 1), joined.groupOf(0).pieces)
    }

    @Test
    fun puzzleCanBeCompletedFromStartToFinish() {
        val viewModel = GameViewModel(context.applicationContext as Application)
        composeRule.setContent {
            GameScreen(viewModel.uiState, onStart = viewModel::start, onRelease = viewModel::release, onBack = {})
        }
        composeRule.waitUntil(LOADING_TIMEOUT) { viewModel.uiState is GameUiState.Playing }
        val message = composeRule.onNodeWithText(context.getString(R.string.game_completed))

        for (piece in 1 until 24) {
            message.assertDoesNotExist()
            val puzzle = (viewModel.uiState as GameUiState.Playing).puzzle
            val neighbour = puzzle.layout.grid.neighboursOf(piece).first()
            val distance = puzzle.groupOf(neighbour).offset - puzzle.groupOf(piece).offset
            composeRule.runOnUiThread { viewModel.release(PieceRelease(piece, distance.x, distance.y, 1f)) }
        }

        message.assertIsDisplayed()
        composeRule.onNodeWithText("100%").assertIsDisplayed()
    }

    @Test
    fun playAfterCompletionStartsANewGame() {
        val viewModel = GameViewModel(context.applicationContext as Application)
        composeRule.runOnUiThread { viewModel.start(0.5f) }
        composeRule.waitUntil(LOADING_TIMEOUT) { viewModel.uiState is GameUiState.Playing }
        val started = viewModel.uiState as GameUiState.Playing
        composeRule.runOnUiThread { viewModel.onPlay() }
        assertSame(started, viewModel.uiState)

        for (piece in 1 until 24) {
            val puzzle = (viewModel.uiState as GameUiState.Playing).puzzle
            val distance = puzzle.groupOf(0).offset - puzzle.groupOf(piece).offset
            composeRule.runOnUiThread { viewModel.release(PieceRelease(piece, distance.x, distance.y, 1f)) }
        }
        composeRule.runOnUiThread { viewModel.onPlay() }

        assertSame(GameUiState.Loading, viewModel.uiState)
    }

    @Test
    fun wholeBoardButtonWorksOnlyAfterZoomingIn() {
        val viewModel = GameViewModel(context.applicationContext as Application)
        composeRule.setContent {
            GameScreen(viewModel.uiState, onStart = viewModel::start, onRelease = viewModel::release, onBack = {})
        }
        composeRule.waitUntil(LOADING_TIMEOUT) { viewModel.uiState is GameUiState.Playing }
        val button = composeRule.onNodeWithText(context.getString(R.string.game_fit_board))
        button.assertIsNotEnabled()

        composeRule
            .onNodeWithContentDescription(context.getString(R.string.game_picture_mountain_lake))
            .performTouchInput {
                pinch(
                    center - Offset(40f, 0f),
                    center - Offset(140f, 0f),
                    center + Offset(40f, 0f),
                    center + Offset(140f, 0f)
                )
            }
        button.assertIsEnabled()

        button.performClick()
        composeRule.waitForIdle()
        button.assertIsNotEnabled()
    }

    @Test
    fun errorOffersToTryAgain() {
        var starts = 0
        composeRule.setContent { GameScreen(GameUiState.Error, onStart = { starts++ }, onRelease = {}, onBack = {}) }
        composeRule.onNodeWithText(context.getString(R.string.game_load_error)).assertIsDisplayed()
        val before = composeRule.runOnIdle { starts }

        composeRule.onNodeWithText(context.getString(R.string.game_retry)).performClick()

        composeRule.runOnIdle { assertEquals(before + 1, starts) }
    }

    @Test
    fun backArrowLeavesTheGame() {
        var left = false
        composeRule.setContent {
            GameScreen(GameUiState.Loading, onStart = {}, onRelease = {}, onBack = { left = true })
        }

        composeRule.onNodeWithContentDescription(context.getString(R.string.game_back)).performClick()

        composeRule.runOnIdle { assertTrue(left) }
    }

    private companion object {
        /** Emulators in CI are slow. */
        const val LOADING_TIMEOUT = 30_000L
    }
}
