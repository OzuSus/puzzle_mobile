package ozu.puzzle.core.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ShuffleTest {
    private val layouts =
        listOf(
            PuzzleLayout(PuzzleGrid(2, 2), 1000f, 1000f),
            PuzzleLayout.forImage(1200, 800, 24),
            PuzzleLayout.forImage(800, 1200, 96),
            PuzzleLayout.forImage(3000, 500, 24),
            PuzzleLayout.forImage(1000, 1000, 300)
        )

    @Test
    fun `every piece starts loose`() {
        val state = shuffled(layouts[1], seed = 1)

        assertEquals((0 until 24).map { setOf(it) }, state.groups.map { it.pieces })
    }

    @Test
    fun `no piece lies outside the board`() = forManyGames { state ->
        for (piece in 0 until state.layout.grid.pieceCount) {
            val position = state.positionOf(piece)
            val room = state.layout.jointRoom - 0.01f
            assertTrue(position.x >= room && position.x + state.layout.pieceWidth <= state.board.width - room)
            assertTrue(position.y >= room && position.y + state.layout.pieceHeight <= state.board.height - room)
        }
    }

    @Test
    fun `no two neighbours start within snapping distance`() = forManyGames { state ->
        for (piece in 0 until state.layout.grid.pieceCount) {
            for (neighbour in state.layout.grid.neighboursOf(piece)) {
                val distance = (state.groupOf(piece).offset - state.groupOf(neighbour).offset).length
                assertTrue(distance > state.layout.pieceSide * 0.25f)
            }
        }
    }

    @Test
    fun `seed decides the positions`() {
        assertEquals(shuffled(layouts[1], seed = 5), shuffled(layouts[1], seed = 5))
        assertNotEquals(shuffled(layouts[1], seed = 5), shuffled(layouts[1], seed = 6))
    }

    private fun shuffled(layout: PuzzleLayout, seed: Long, screenAspectRatio: Float = 0.5f) =
        shuffledPuzzle(layout, BoardSize.forPicture(layout, screenAspectRatio), seed)

    private fun forManyGames(check: (PuzzleState) -> Unit) {
        for (layout in layouts) {
            for (screenAspectRatio in listOf(0.5f, 1f, 2f)) {
                for (seed in 0L until 20) check(shuffled(layout, seed, screenAspectRatio))
            }
        }
    }
}
