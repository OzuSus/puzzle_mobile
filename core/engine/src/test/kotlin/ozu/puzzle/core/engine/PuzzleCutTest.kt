package ozu.puzzle.core.engine

import kotlin.math.abs
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PuzzleCutTest {
    private val layout = PuzzleLayout.forImage(1200, 800, 24)
    private val grid = layout.grid
    private val pieces = 0 until grid.pieceCount
    private val cut = PuzzleCut(layout, seed = 7)

    @Test
    fun `every piece of the grid has a closed outline`() {
        val outlines = pieces.map(cut::outlineOf)

        assertEquals(24, outlines.distinct().size)
        outlines.forEach {
            assertEquals(it.top.end, it.right.start)
            assertEquals(it.right.end, it.bottom.start)
            assertEquals(it.bottom.end, it.left.start)
            assertEquals(it.left.end, it.start)
        }
    }

    @Test
    fun `tab and socket of neighbouring pieces have the same cut line`() {
        for (piece in pieces) {
            val outline = cut.outlineOf(piece)
            if (grid.columnOf(piece) < grid.columns - 1) {
                assertEquals(outline.right, cut.outlineOf(piece + 1).left.reversed())
            }
            if (grid.rowOf(piece) < grid.rows - 1) {
                assertEquals(outline.bottom, cut.outlineOf(piece + grid.columns).top.reversed())
            }
        }
    }

    @Test
    fun `edges on the border are flat and all others have a joint`() {
        for (piece in pieces) {
            val outline = cut.outlineOf(piece)
            val row = grid.rowOf(piece)
            val column = grid.columnOf(piece)

            assertEquals(row == 0, outline.top.isFlat())
            assertEquals(row == grid.rows - 1, outline.bottom.isFlat())
            assertEquals(column == 0, outline.left.isFlat())
            assertEquals(column == grid.columns - 1, outline.right.isFlat())
        }
    }

    @Test
    fun `same seed gives the same pieces`() {
        val again = PuzzleCut(layout, seed = 7)

        pieces.forEach { assertEquals(cut.outlineOf(it), again.outlineOf(it)) }
    }

    @Test
    fun `another seed gives other pieces`() {
        val other = PuzzleCut(layout, seed = 8)

        pieces.forEach { assertNotEquals(cut.outlineOf(it), other.outlineOf(it)) }
    }

    @Test
    fun `tabs point in both directions`() {
        val directions = pieces.filter { grid.rowOf(it) > 0 }.map { cut.outlineOf(it).top.signedHeight() > 0 }

        assertEquals(setOf(true, false), directions.toSet())
    }

    @Test
    fun `joints are 20 to 25 percent of the piece side high`() {
        for (seed in 0L until 50) {
            innerLines(PuzzleCut(layout, seed)).forEach {
                assertTrue(it.height() / layout.pieceSide in 0.1999f..0.2501f)
            }
        }
    }

    @Test
    fun `joints of one piece never touch each other`() {
        // Pieces of an extreme picture are far from square, which leaves the least room for joints.
        listOf(layout, PuzzleLayout.forImage(1000, 1000, 300), PuzzleLayout.forImage(3000, 500, 24)).forEach { layout ->
            for (seed in 0L until 20) {
                val cut = PuzzleCut(layout, seed)
                for (piece in 0 until layout.grid.pieceCount) {
                    val outline = cut.outlineOf(piece)
                    val joints =
                        listOf(outline.top, outline.right, outline.bottom, outline.left).map { line ->
                            line.sample(steps = 8).filter { line.distanceTo(it) > layout.pieceSide * 0.01f }
                        }
                    val gap = layout.pieceSide * 0.05f
                    for (a in joints.indices) {
                        for (b in a + 1 until joints.size) {
                            val touching = joints[a].any { p -> joints[b].any { q -> p.isNear(q, gap) } }
                            assertFalse("Piece $piece of $layout with seed $seed", touching)
                        }
                    }
                }
            }
        }
    }

    private fun innerLines(cut: PuzzleCut): List<CutLine> = pieces.flatMap { piece ->
        listOfNotNull(
            cut.outlineOf(piece).top.takeIf { grid.rowOf(piece) > 0 },
            cut.outlineOf(piece).left.takeIf { grid.columnOf(piece) > 0 }
        )
    }

    /** Distance from the straight line between both ends. Edges are horizontal or vertical. */
    private fun CutLine.signedDistanceTo(point: Point): Float =
        if (start.y == end.y) point.y - start.y else point.x - start.x

    private fun CutLine.distanceTo(point: Point) = abs(signedDistanceTo(point))

    private fun CutLine.signedHeight() = sample(steps = 20).map { signedDistanceTo(it) }.maxBy { abs(it) }

    private fun CutLine.isFlat() = height() < 0.01f

    private fun CutLine.height() = abs(signedHeight())

    private fun Point.isNear(other: Point, distance: Float) = abs(x - other.x) < distance && abs(y - other.y) < distance
}
