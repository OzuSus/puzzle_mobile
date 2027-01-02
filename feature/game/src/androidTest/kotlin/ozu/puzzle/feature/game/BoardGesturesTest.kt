package ozu.puzzle.feature.game

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.TouchInjectionScope
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class BoardGesturesTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val events = mutableListOf<String>()
    private var dragged = Offset.Zero
    private var panned = Offset.Zero
    private var zoomed = 1f

    /** Pieces are everywhere in the left half. */
    private val listener =
        object : BoardGestureListener {
            override fun isPieceAt(position: Offset) = position.x < HALF

            override fun onDragStart(position: Offset) {
                events += "start"
            }

            override fun onDrag(distance: Offset) {
                dragged += distance
            }

            override fun onDragEnd() {
                events += "end"
            }

            override fun onMoveCamera(pan: Offset, zoom: Float, focus: Offset) {
                panned += pan
                zoomed *= zoom
            }

            override fun onDoubleTapEmptyArea() {
                events += "double tap"
            }
        }

    @Before
    fun showBoard() = composeRule.setContent {
        Box(Modifier.size(300.dp).testTag(BOARD).pointerInput(Unit) { detectBoardGestures(listener) })
    }

    @Test
    fun fingerOnAPieceDragsIt() {
        touch {
            down(Offset(50f, 50f))
            repeat(5) { moveBy(Offset(20f, 10f)) }
            up()
        }

        assertEquals(listOf("start", "end"), events)
        assertEquals(Offset(100f, 50f), dragged)
        assertEquals(Offset.Zero, panned)
    }

    @Test
    fun fingerOnAnEmptyAreaMovesTheBoard() {
        touch {
            down(Offset(HALF + 50f, 50f))
            repeat(5) { moveBy(Offset(-20f, 10f)) }
            up()
        }

        assertEquals(emptyList<String>(), events)
        assertEquals(Offset(-100f, 50f), panned)
    }

    @Test
    fun secondFingerPutsThePieceDownAndZooms() {
        touch {
            down(0, Offset(50f, 50f))
            repeat(5) { moveBy(0, Offset(10f, 0f)) }
            down(1, Offset(50f, 200f))
            repeat(5) { moveBy(1, Offset(0f, 30f)) }
            up(1)
            // The remaining finger moves the board and does not pick up a piece.
            repeat(5) { moveBy(0, Offset(10f, 0f)) }
            up(0)
        }

        assertEquals(listOf("start", "end"), events)
        assertEquals(Offset(50f, 0f), dragged)
        assertTrue("Zoom was $zoomed", zoomed > 1.5f)
    }

    @Test
    fun cancelledTouchPutsThePieceDown() {
        touch {
            down(Offset(50f, 50f))
            repeat(5) { moveBy(Offset(20f, 0f)) }
            cancel()
        }

        assertEquals(listOf("start", "end"), events)
    }

    @Test
    fun doubleTapCountsOnlyOnAnEmptyArea() {
        doubleTap(Offset(50f, 50f))
        assertEquals(emptyList<String>(), events)

        doubleTap(Offset(HALF + 50f, 50f))
        assertEquals(listOf("double tap"), events)
    }

    private fun doubleTap(position: Offset) = touch {
        repeat(2) {
            down(position)
            up()
            advanceEventTime(100)
        }
    }

    private fun touch(gesture: TouchInjectionScope.() -> Unit) {
        composeRule.onNodeWithTag(BOARD).performTouchInput(gesture)
        composeRule.waitForIdle()
    }

    private companion object {
        const val BOARD = "board"
        const val HALF = 150f
    }
}
