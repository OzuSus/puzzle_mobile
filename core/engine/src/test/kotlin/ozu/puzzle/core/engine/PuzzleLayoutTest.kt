package ozu.puzzle.core.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class PuzzleLayoutTest {
    @Test
    fun `layout does not depend on the image resolution`() {
        assertEquals(PuzzleLayout.forImage(1200, 800, 24), PuzzleLayout.forImage(2400, 1600, 24))
    }

    @Test
    fun `long side of the picture has a fixed length`() {
        assertEquals(1000f, PuzzleLayout.forImage(1200, 800, 24).pictureWidth, 0.001f)
        assertEquals(1000f, PuzzleLayout.forImage(800, 1200, 24).pictureHeight, 0.001f)
    }

    @Test
    fun `pieces are numbered row by row`() {
        val layout = PuzzleLayout(PuzzleGrid(rows = 2, columns = 3), 300f, 200f)

        assertEquals(Point(0f, 0f), layout.homeOf(0))
        assertEquals(Point(200f, 0f), layout.homeOf(2))
        assertEquals(Point(0f, 100f), layout.homeOf(3))
    }

    @Test
    fun `picture without a size is rejected`() {
        assertThrows(IllegalArgumentException::class.java) { PuzzleLayout(PuzzleGrid(2, 2), 0f, 10f) }
    }
}
