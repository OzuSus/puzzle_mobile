package ozu.puzzle.feature.game

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import kotlin.math.min
import ozu.puzzle.core.engine.BoardSize

/**
 * Which part of the board is on screen.
 *
 * @property scale pixels on screen per board unit
 * @property offset place of the top left corner of the board on screen
 */
internal data class BoardCamera(val scale: Float, val offset: Offset) {
    companion object {
        /** Shows the whole board in the middle of the screen. */
        fun fit(board: BoardSize, screen: Size): BoardCamera {
            val scale = min(screen.width / board.width, screen.height / board.height)
            return BoardCamera(
                scale,
                Offset((screen.width - board.width * scale) / 2, (screen.height - board.height * scale) / 2)
            )
        }
    }
}
