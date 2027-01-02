package ozu.puzzle.feature.game

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.lerp
import androidx.compose.ui.util.lerp
import kotlin.math.max
import kotlin.math.min
import ozu.puzzle.core.engine.BoardSize
import ozu.puzzle.core.engine.Point

/**
 * Which part of the board is on screen.
 *
 * @property scale pixels on screen per board unit
 * @property offset place of the top left corner of the board on screen
 */
internal data class BoardCamera(val scale: Float, val offset: Offset) {
    fun toBoard(onScreen: Offset): Point {
        val onBoard = (onScreen - offset) / scale
        return Point(onBoard.x, onBoard.y)
    }

    companion object {
        fun lerp(from: BoardCamera, to: BoardCamera, fraction: Float) =
            BoardCamera(lerp(from.scale, to.scale, fraction), lerp(from.offset, to.offset, fraction))
    }
}

/**
 * Keeps the camera on the board.
 *
 * @param maxScale largest zoom. The whole board always fits at the smallest one.
 */
internal class CameraLimits(private val board: BoardSize, private val screen: Size, maxScale: Float) {
    private val minScale = min(screen.width / board.width, screen.height / board.height)
    private val maxScale = max(minScale, maxScale)

    /** Shows the whole board in the middle of the screen. */
    val wholeBoard = place(minScale, Offset.Zero)

    /** Shows an area of the board in the middle of the screen, as large as the limits allow. */
    fun show(topLeft: Point, width: Float, height: Float): BoardCamera {
        val scale = min(screen.width / width, screen.height / height).coerceIn(minScale, maxScale)
        val center = Offset(topLeft.x + width / 2, topLeft.y + height / 2)
        return place(scale, Offset(screen.width / 2, screen.height / 2) - center * scale)
    }

    /** Zooms around [focus], so that the board under the fingers stays there, and then moves by [pan]. */
    fun move(camera: BoardCamera, pan: Offset, zoom: Float, focus: Offset): BoardCamera {
        val scale = (camera.scale * zoom).coerceIn(minScale, maxScale)
        return place(scale, focus + pan - (focus - camera.offset) * (scale / camera.scale))
    }

    private fun place(scale: Float, offset: Offset) = BoardCamera(
        scale,
        Offset(
            place(board.width * scale, screen.width, offset.x),
            place(board.height * scale, screen.height, offset.y)
        )
    )

    /** Centres a board that is smaller than the screen. A larger one always covers the whole screen. */
    private fun place(boardLength: Float, screenLength: Float, offset: Float) = if (boardLength <= screenLength) {
        (screenLength - boardLength) / 2
    } else {
        offset.coerceIn(screenLength - boardLength, 0f)
    }
}
