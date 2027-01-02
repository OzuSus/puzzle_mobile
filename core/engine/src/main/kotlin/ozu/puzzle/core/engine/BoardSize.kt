package ozu.puzzle.core.engine

import kotlin.math.max
import kotlin.math.sqrt

/** The area in which pieces can lie, in board units. Its top left corner is at 0, 0. */
data class BoardSize(val width: Float, val height: Float) {
    companion object {
        /** Keeps the board usable on very long or wide screens and in small windows. */
        private val aspectRatios = 0.4f..2.5f

        /** Room for the scattered pieces, as a multiple of the area of the picture. */
        private const val AREA = 2.5f

        /** Room around the finished picture, as a multiple of its size. */
        private const val MARGIN = 1.1f

        /**
         * The smallest board with the shape of the screen that leaves enough room around the picture. The same shape
         * as the screen means that no space is wasted when the whole board is visible.
         */
        fun forPicture(layout: PuzzleLayout, screenAspectRatio: Float): BoardSize {
            val ratio = screenAspectRatio.coerceIn(aspectRatios)
            val minWidth = layout.pictureWidth * MARGIN + 2 * layout.jointRoom
            val minHeight = layout.pictureHeight * MARGIN + 2 * layout.jointRoom
            val minArea = layout.pictureWidth * layout.pictureHeight * AREA
            val width = max(max(minWidth, minHeight * ratio), sqrt(minArea * ratio))
            return BoardSize(width, width / ratio)
        }
    }
}
