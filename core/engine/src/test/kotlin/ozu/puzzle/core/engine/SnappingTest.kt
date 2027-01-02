package ozu.puzzle.core.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SnappingTest {
    // Pieces are 100 x 100. 0 1 2 in the first row, 3 4 5 in the second one.
    private val layout = PuzzleLayout(PuzzleGrid(rows = 2, columns = 3), 300f, 200f)
    private val board = BoardSize(1000f, 1000f)
    private val limit = 25f

    @Test
    fun `limit is the smaller of a quarter of the piece and the distance on screen`() {
        assertEquals(25f, layout.snapLimit(maxOnScreen = 60f))
        assertEquals(10f, layout.snapLimit(maxOnScreen = 10f))
    }

    @Test
    fun `piece snaps just inside and exactly at the limit`() {
        for (distance in listOf(0f, 24.9f, 25f)) {
            val result = stateOf(loose(0, 300f, 300f), loose(1, 300f + distance, 300f)).release(1, limit)

            assertEquals(1, result.joinedGroups)
            assertEquals(listOf(PieceGroup(setOf(0, 1), Point(300f, 300f))), result.state.groups)
        }
    }

    @Test
    fun `piece just outside the limit stays where it is`() {
        val state = stateOf(loose(0, 300f, 300f), loose(1, 325.1f, 300f))

        assertEquals(ReleaseResult(state, joinedGroups = 0), state.release(1, limit))
    }

    @Test
    fun `limit is measured in every direction`() {
        // 20 to the side and 20 down is 28 away.
        val state = stateOf(loose(0, 300f, 300f), loose(1, 320f, 320f))

        assertEquals(0, state.release(1, limit).joinedGroups)
    }

    @Test
    fun `released group moves to the group that stands still`() {
        val state = stateOf(loose(0, 300f, 300f), loose(1, 310f, 300f))

        assertEquals(Point(300f, 300f), state.release(1, limit).state.groups.single().offset)
        assertEquals(Point(310f, 300f), state.release(0, limit).state.groups.single().offset)
    }

    @Test
    fun `pieces that are not neighbours never snap`() {
        // 0 and 2 are in the same row, 0 and 4 touch only at a corner.
        val state = stateOf(loose(0, 300f, 300f), loose(2, 300f, 300f), loose(4, 300f, 300f))

        assertEquals(0, state.copy(groups = state.groups.take(2)).release(0, limit).joinedGroups)
        assertEquals(0, state.copy(groups = listOf(state.groups[0], state.groups[2])).release(0, limit).joinedGroups)
    }

    @Test
    fun `two groups join`() {
        val state =
            stateOf(
                PieceGroup(setOf(0, 1), Point(300f, 300f)),
                PieceGroup(setOf(4, 5), Point(310f, 295f))
            )

        assertEquals(
            listOf(PieceGroup(setOf(0, 1, 4, 5), Point(300f, 300f))),
            state.release(5, limit).state.groups
        )
    }

    @Test
    fun `one release joins several groups`() {
        val state = stateOf(loose(0, 300f, 300f), loose(2, 300f, 310f), loose(4, 310f, 300f), loose(1, 302f, 302f))

        val result = state.release(1, limit)

        assertEquals(3, result.joinedGroups)
        assertEquals(setOf(0, 1, 2, 4), result.state.groups.single().pieces)
    }

    @Test
    fun `join can bring the next group within the limit`() {
        // 2 is 40 away from the released piece 1, and 20 after 1 has moved to 0.
        val state = stateOf(loose(0, 300f, 300f), loose(2, 280f, 300f), loose(1, 320f, 300f))

        assertEquals(2, state.release(1, limit).joinedGroups)
    }

    @Test
    fun `result does not depend on the order of groups`() {
        val groups = listOf(loose(0, 300f, 300f), loose(2, 310f, 300f), loose(4, 300f, 312f), loose(1, 306f, 304f))

        val results = listOf(groups, groups.reversed(), groups.drop(2) + groups.take(2))
            .map { stateOf(*it.toTypedArray()).release(1, limit).state.groups.toSet() }

        assertEquals(1, results.toSet().size)
    }

    @Test
    fun `only the released group is checked`() {
        val state = stateOf(loose(0, 300f, 300f), loose(1, 305f, 300f), loose(5, 600f, 600f))

        assertEquals(0, state.release(5, limit).joinedGroups)
    }

    @Test
    fun `group that would reach over the edge of the board moves inside`() {
        // 0 stands at the right edge of the board, so its right neighbour has no room there.
        val state = stateOf(loose(0, 875f, 300f), loose(1, 870f, 300f))

        val joined = state.release(1, limit).state

        assertEquals(setOf(0, 1), joined.groups.single().pieces)
        assertEquals(775f, joined.positionOf(0).x)
        assertEquals(875f, joined.positionOf(1).x)
    }

    @Test
    fun `joined group does not hide smaller ones`() {
        val state = stateOf(loose(0, 300f, 300f), loose(5, 320f, 320f), loose(1, 310f, 300f))

        assertEquals(listOf(setOf(0, 1), setOf(5)), state.release(1, limit).state.groups.map { it.pieces })
    }

    @Test
    fun `released piece stays above pieces of the same size`() {
        val state = stateOf(loose(0, 300f, 300f), loose(5, 320f, 320f)).bringToFront(0)

        assertEquals(listOf(5, 0), state.release(0, limit).state.groups.map { it.pieces.single() })
    }

    @Test
    fun `progress goes from 0 to 1`() {
        val start = shuffledPuzzle(layout, board, seed = 1)

        assertEquals(0f, start.progress)
        assertEquals(0.2f, stateOf(PieceGroup(setOf(0, 1), Point.Zero), *looseFrom(2)).progress)
        assertEquals(1f, stateOf(PieceGroup((0..5).toSet(), Point.Zero)).progress)
    }

    @Test
    fun `completion is reported once`() {
        val almost = stateOf(PieceGroup(setOf(0, 1, 2, 3, 4), Point(300f, 300f)), loose(5, 300f, 300f))

        val finished = almost.release(5, limit)
        val draggedAgain = finished.state.moveBy(0, Point(50f, 50f)).release(0, limit)

        assertTrue(finished.isCompletion)
        assertTrue(draggedAgain.state.isComplete)
        assertFalse(draggedAgain.isCompletion)
    }

    @Test
    fun `join before the last one is not a completion`() {
        val state = stateOf(loose(0, 300f, 300f), loose(1, 300f, 300f), loose(5, 600f, 600f))

        assertFalse(state.release(1, limit).isCompletion)
    }

    @Test
    fun `every shuffled game can be completed`() {
        for (targetPieces in listOf(24, 300)) {
            val layout = PuzzleLayout.forImage(1200, 800, targetPieces)
            var state = shuffledPuzzle(layout, BoardSize.forPicture(layout, 0.5f), seed = 3)
            var completions = 0

            for (piece in 1 until layout.grid.pieceCount) {
                val neighbour = layout.grid.neighboursOf(piece).first()
                val distance = state.groupOf(neighbour).offset - state.groupOf(piece).offset + Point(3f, -2f)
                val result = state.bringToFront(piece).moveBy(piece, distance).release(piece, layout.snapLimit(8f))
                state = result.state
                if (result.isCompletion) completions++
            }

            assertEquals(1, completions)
            assertEquals(1f, state.progress)
        }
    }

    private fun stateOf(vararg groups: PieceGroup) = PuzzleState(layout, board, groups.toList())

    private fun looseFrom(first: Int) = (first..5).map { loose(it, 500f, 500f) }.toTypedArray()

    /** A piece whose group has this offset, so two pieces fit when their numbers are equal. */
    private fun loose(piece: Int, offsetX: Float, offsetY: Float) = PieceGroup(setOf(piece), Point(offsetX, offsetY))
}
