package ozu.puzzle.core.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class PuzzleGridTest {
    @Test
    fun `piece count equals rows times columns`() {
        assertEquals(24, PuzzleGrid(rows = 4, columns = 6).pieceCount)
    }

    @Test
    fun `landscape image gets more columns than rows`() {
        assertEquals(PuzzleGrid(rows = 4, columns = 6), PuzzleGrid.forImage(1200, 800, 24))
    }

    @Test
    fun `portrait image gets more rows than columns`() {
        assertEquals(PuzzleGrid(rows = 6, columns = 4), PuzzleGrid.forImage(800, 1200, 24))
    }

    @Test
    fun `square image gets a square grid`() {
        assertEquals(PuzzleGrid(rows = 10, columns = 10), PuzzleGrid.forImage(1000, 1000, 100))
    }

    @Test
    fun `extreme aspect ratios keep the minimum side`() {
        assertEquals(PuzzleGrid(rows = 2, columns = 12), PuzzleGrid.forImage(10_000, 100, 24))
        assertEquals(PuzzleGrid(rows = 12, columns = 2), PuzzleGrid.forImage(100, 10_000, 24))
    }

    @Test
    fun `neighbours share an edge`() {
        val grid = PuzzleGrid(rows = 3, columns = 3)

        assertEquals(listOf(1, 3), grid.neighboursOf(0))
        assertEquals(listOf(1, 3, 5, 7), grid.neighboursOf(4))
        assertEquals(listOf(5, 7), grid.neighboursOf(8))
    }

    @Test
    fun `invalid input is rejected`() {
        assertThrows(IllegalArgumentException::class.java) { PuzzleGrid(rows = 1, columns = 5) }
        assertThrows(IllegalArgumentException::class.java) { PuzzleGrid.forImage(0, 100, 24) }
        assertThrows(IllegalArgumentException::class.java) { PuzzleGrid.forImage(100, 100, 3) }
    }
}
