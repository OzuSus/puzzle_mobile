package ozu.puzzle.core.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardSizeTest {
    private val layout = PuzzleLayout.forImage(1200, 800, 24)

    @Test
    fun `board has the shape of the screen`() {
        val board = BoardSize.forPicture(layout, screenAspectRatio = 0.5f)

        assertEquals(0.5f, board.width / board.height, 0.001f)
    }

    @Test
    fun `board leaves room around the finished picture`() {
        for (ratio in listOf(0.01f, 0.5f, 1f, 2f, 100f)) {
            val board = BoardSize.forPicture(layout, ratio)

            assertTrue(board.width >= layout.pictureWidth * 1.1f)
            assertTrue(board.height >= layout.pictureHeight * 1.1f)
            assertTrue(board.width * board.height >= layout.pictureWidth * layout.pictureHeight * 2.49f)
        }
    }
}
