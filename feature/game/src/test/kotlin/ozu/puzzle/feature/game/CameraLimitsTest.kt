package ozu.puzzle.feature.game

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import org.junit.Assert.assertEquals
import org.junit.Test
import ozu.puzzle.core.engine.BoardSize
import ozu.puzzle.core.engine.Point

class CameraLimitsTest {
    private val board = BoardSize(1000f, 1000f)
    private val limits = CameraLimits(board, screen = Size(500f, 900f), maxScale = 3f)
    private val center = Offset(250f, 450f)

    @Test
    fun `whole board fits and is centred`() {
        assertEquals(BoardCamera(scale = 0.5f, offset = Offset(0f, 200f)), limits.wholeBoard)
        assertEquals(
            BoardCamera(scale = 0.5f, offset = Offset(200f, 0f)),
            CameraLimits(board, screen = Size(900f, 500f), maxScale = 3f).wholeBoard
        )
    }

    @Test
    fun `zoom stops at the minimum and the maximum`() {
        assertEquals(limits.wholeBoard, limits.move(limits.wholeBoard, Offset.Zero, zoom = 0.1f, focus = center))
        assertEquals(3f, limits.move(limits.wholeBoard, Offset.Zero, zoom = 100f, focus = center).scale)
    }

    @Test
    fun `whole board stays reachable when the maximum is too small`() {
        val limits = CameraLimits(board, screen = Size(500f, 900f), maxScale = 0.1f)

        assertEquals(0.5f, limits.move(limits.wholeBoard, Offset.Zero, zoom = 2f, focus = center).scale)
    }

    @Test
    fun `point between the fingers does not drift`() {
        var camera = limits.move(limits.wholeBoard, Offset.Zero, zoom = 3f, focus = center)
        val focus = Offset(200f, 500f)
        val before = camera.toBoard(focus)

        repeat(20) { camera = limits.move(camera, Offset.Zero, zoom = 1.03f, focus = focus) }
        repeat(20) { camera = limits.move(camera, Offset.Zero, zoom = 1 / 1.03f, focus = focus) }

        assertEquals(before.x, camera.toBoard(focus).x, 0.1f)
        assertEquals(before.y, camera.toBoard(focus).y, 0.1f)
    }

    @Test
    fun `board follows the fingers while panning`() {
        val camera = limits.move(limits.wholeBoard, Offset.Zero, zoom = 4f, focus = center)

        val moved = limits.move(camera, pan = Offset(30f, -20f), zoom = 1f, focus = center)

        assertEquals(camera.offset + Offset(30f, -20f), moved.offset)
    }

    @Test
    fun `area is shown in the middle of the screen`() {
        // 250 x 300 board units fit twice as large.
        val camera = limits.show(Point(400f, 300f), width = 250f, height = 300f)

        assertEquals(2f, camera.scale)
        assertEquals(Point(525f, 450f), camera.toBoard(center))
    }

    @Test
    fun `panning stops at the edge of the board`() {
        val camera = limits.move(limits.wholeBoard, Offset.Zero, zoom = 4f, focus = center)

        assertEquals(Offset.Zero, limits.move(camera, Offset(9999f, 9999f), zoom = 1f, focus = center).offset)
        // The board is 2000 pixels wide and high at this zoom level.
        assertEquals(
            Offset(-1500f, -1100f),
            limits.move(camera, Offset(-9999f, -9999f), zoom = 1f, focus = center).offset
        )
    }
}
