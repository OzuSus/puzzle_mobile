package ozu.puzzle.core.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PuzzleStateTest {
    // Pieces are 100 x 100. 0 1 2 in the first row, 3 4 5 in the second one.
    private val layout = PuzzleLayout(PuzzleGrid(rows = 2, columns = 3), 300f, 200f)
    private val cut = PuzzleCut(layout, seed = 1)
    private val board = BoardSize(1000f, 1000f)

    @Test
    fun `touch selects the topmost piece`() {
        val state = stateOf(pieceAt(0, 400f, 400f), pieceAt(5, 420f, 420f))

        assertEquals(5, state.pieceAt(Point(470f, 470f), cut, minTouchSize = 0f))
        assertEquals(0, state.bringToFront(0).pieceAt(Point(470f, 470f), cut, minTouchSize = 0f))
    }

    @Test
    fun `touch follows the shape of the piece`() {
        val outline = cut.outlineOf(0)
        val tabOrSocket = outline.right.sample(20).maxBy { kotlin.math.abs(it.x - 100f) }
        val isTab = tabOrSocket.x > 100f
        val beforeTip = Point(tabOrSocket.x + if (isTab) -5f else 5f, tabOrSocket.y)

        assertEquals(isTab, outline.contains(beforeTip))
        assertTrue(outline.contains(Point(50f, 50f)))
    }

    @Test
    fun `small pieces have a minimum touch area`() {
        val state = stateOf(pieceAt(0, 400f, 400f))
        val besideThePiece = Point(560f, 450f)

        assertNull(state.pieceAt(besideThePiece, cut, minTouchSize = 200f))
        assertEquals(0, state.pieceAt(besideThePiece, cut, minTouchSize = 220f))
    }

    @Test
    fun `nearest piece wins when touch areas overlap`() {
        val state = stateOf(pieceAt(0, 300f, 400f), pieceAt(5, 600f, 400f))

        assertEquals(0, state.pieceAt(Point(480f, 450f), cut, minTouchSize = 400f))
        assertEquals(5, state.pieceAt(Point(520f, 450f), cut, minTouchSize = 400f))
    }

    @Test
    fun `touch on an empty area selects nothing`() {
        val state = stateOf(pieceAt(0, 400f, 400f))

        assertNull(state.pieceAt(Point(900f, 900f), cut, minTouchSize = 150f))
    }

    @Test
    fun `dragging moves only the group of the piece and keeps its layout`() {
        val group = PieceGroup(setOf(0, 1), Point(300f, 300f))
        val state = stateOf(group, pieceAt(5, 700f, 700f))

        val moved = state.moveBy(1, Point(10f, -20f))

        assertEquals(Point(310f, 280f), moved.positionOf(0))
        assertEquals(Point(410f, 280f), moved.positionOf(1))
        assertEquals(Point(700f, 700f), moved.positionOf(5))
    }

    @Test
    fun `dragged group is drawn on top`() {
        val state = stateOf(pieceAt(0, 100f, 100f), pieceAt(1, 300f, 100f), pieceAt(2, 500f, 100f))

        assertEquals(listOf(1, 2, 0), state.bringToFront(0).groups.map { it.pieces.single() })
    }

    @Test
    fun `piece released outside the board returns to just inside its edge`() {
        val state = stateOf(pieceAt(0, 400f, 400f))

        // 25 units are kept free for a tab.
        assertEquals(
            Point(25f, 25f),
            state.moveBy(0, Point(-5000f, -5000f)).release(0, snapLimit = 25f).state.positionOf(0)
        )
        assertEquals(
            Point(875f, 875f),
            state.moveBy(0, Point(5000f, 5000f)).release(0, snapLimit = 25f).state.positionOf(0)
        )
    }

    @Test
    fun `group released outside the board returns as a whole`() {
        val state = stateOf(PieceGroup(setOf(1, 2, 5), Point(300f, 300f)))

        val released = state.moveBy(5, Point(5000f, -5000f)).release(5, snapLimit = 25f).state

        assertEquals(Point(775f, 25f), released.positionOf(1))
        assertEquals(Point(875f, 125f), released.positionOf(5))
    }

    @Test
    fun `release inside the board does not move a piece`() {
        val state = stateOf(pieceAt(0, 400f, 400f))

        assertEquals(state, state.release(0, snapLimit = 25f).state)
    }

    private fun stateOf(vararg groups: PieceGroup) = PuzzleState(layout, board, groups.toList())

    private fun pieceAt(piece: Int, x: Float, y: Float) = PieceGroup(setOf(piece), Point(x, y) - layout.homeOf(piece))
}
