package ozu.puzzle.feature.game

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import ozu.puzzle.core.engine.BoardSize
import ozu.puzzle.core.engine.PieceGroup
import ozu.puzzle.core.engine.Point
import ozu.puzzle.core.engine.PuzzleCut
import ozu.puzzle.core.engine.PuzzleGrid
import ozu.puzzle.core.engine.PuzzleLayout
import ozu.puzzle.core.engine.PuzzleState

class BoardControllerTest {
    // Pieces are 100 x 100 board units. The groups start at 300, 300 and 500, 600.
    private val layout = PuzzleLayout(PuzzleGrid(rows = 2, columns = 2), 200f, 200f)
    private val puzzle =
        PuzzleState(
            layout,
            BoardSize(1000f, 1000f),
            listOf(PieceGroup(setOf(0, 1), Point(300f, 300f)), PieceGroup(setOf(2), Point(500f, 500f)))
        )
    private val releases = mutableListOf<PieceRelease>()
    private val controller =
        BoardController(puzzle, PuzzleCut(layout, seed = 1), density = 2f, CoroutineScope(Job()), releases::add)
            .apply { onScreenSize(Size(500f, 500f)) }

    @Test
    fun `touch finds pieces at every zoom level`() {
        assertTrue(controller.isPieceAt(onScreen(350f, 350f)))
        assertFalse(controller.isPieceAt(onScreen(800f, 200f)))

        controller.onMoveCamera(Offset.Zero, zoom = 2f, focus = Offset(250f, 250f))

        assertTrue(controller.isPieceAt(onScreen(350f, 350f)))
        assertFalse(controller.isPieceAt(onScreen(600f, 300f)))
    }

    @Test
    fun `whole group is lifted and follows the finger`() {
        controller.onDragStart(onScreen(450f, 350f))
        controller.onDrag(Offset(50f, 10f))

        assertEquals(LiftedGroup(piece = 1, pieces = setOf(0, 1)), controller.lifted)
        // 1 pixel is 2 board units while the whole board is visible.
        assertEquals(Point(400f, 320f), controller.liftedOffset)
    }

    @Test
    fun `release reports the distance and keeps the group lifted until it has settled`() {
        controller.onDragStart(onScreen(350f, 350f))
        controller.onDrag(Offset(50f, 10f))
        controller.onDrag(Offset(-10f, 0f))
        controller.onDragEnd()

        val release = releases.single()
        assertEquals(0, release.piece)
        assertEquals(80f, release.distanceX, 0.01f)
        assertEquals(20f, release.distanceY, 0.01f)
        assertTrue(checkNotNull(controller.lifted).isReleased)
    }

    @Test
    fun `second end of a drag is ignored`() {
        controller.onDragStart(onScreen(350f, 350f))
        controller.onDragEnd()
        controller.onDragEnd()

        assertEquals(1, releases.size)
    }

    @Test
    fun `snapping distance on screen is the same at every zoom level`() {
        for (zoom in listOf(1f, 1.7f, 1.5f)) {
            controller.onMoveCamera(Offset.Zero, zoom, focus = Offset(200f, 200f))
            controller.onDragStart(onScreen(350f, 350f))
            controller.onDragEnd()

            // 24dp at 2 pixels per dp.
            assertEquals(48f, releases.last().maxSnapDistance * controller.camera.scale, 0.01f)
        }
    }

    @Test
    fun `whole board can be shown only after zooming in`() {
        assertFalse(controller.canShowWholeBoard)

        controller.onMoveCamera(Offset.Zero, zoom = 2f, focus = Offset(250f, 250f))
        assertTrue(controller.canShowWholeBoard)

        controller.onMoveCamera(Offset.Zero, zoom = 0.1f, focus = Offset(250f, 250f))
        assertFalse(controller.canShowWholeBoard)
    }

    @Test
    fun `new screen size shows the whole board again`() {
        controller.onMoveCamera(Offset.Zero, zoom = 3f, focus = Offset.Zero)

        controller.onScreenSize(Size(1000f, 500f))

        assertEquals(BoardCamera(scale = 0.5f, offset = Offset(250f, 0f)), controller.camera)
    }

    private fun onScreen(x: Float, y: Float) = Offset(x, y) * controller.camera.scale + controller.camera.offset
}
