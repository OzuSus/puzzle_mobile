package ozu.puzzle.core.engine

import kotlin.math.max
import kotlin.math.min

/**
 * The finished picture and its grid, measured in board units.
 *
 * Board units do not depend on the image resolution or the screen, so positions stay valid on every device.
 * Pieces are numbered row by row, starting with 0 at the top left.
 */
data class PuzzleLayout(val grid: PuzzleGrid, val pictureWidth: Float, val pictureHeight: Float) {
    init {
        require(pictureWidth > 0 && pictureHeight > 0) { "Picture size must be positive" }
    }

    val pieceWidth: Float get() = pictureWidth / grid.columns
    val pieceHeight: Float get() = pictureHeight / grid.rows

    /** The shorter side of a piece. Joints and snapping are measured against it. */
    val pieceSide: Float get() = min(pieceWidth, pieceHeight)

    /**
     * The largest distance from the right place at which a piece still snaps.
     *
     * @param maxOnScreen limit for the finger, converted from the screen to board units at the current zoom level
     */
    fun snapLimit(maxOnScreen: Float): Float = min(pieceSide * SNAP_LIMIT, maxOnScreen)

    /** Free space along the edge of the board, so that tabs do not reach over it either. */
    internal val jointRoom: Float get() = pieceSide * Joint.MAX_HEIGHT

    /** Centre of a piece, measured from its top left corner. */
    internal val pieceCenter: Point get() = Point(pieceWidth / 2, pieceHeight / 2)

    /** Top left corner of the cell of [piece] in the finished picture, without its tabs. */
    fun homeOf(piece: Int): Point = Point(grid.columnOf(piece) * pieceWidth, grid.rowOf(piece) * pieceHeight)

    companion object {
        const val LONG_SIDE = 1000f

        /** As a fraction of [pieceSide]. */
        internal const val SNAP_LIMIT = 0.25f

        fun forImage(imageWidth: Int, imageHeight: Int, targetPieces: Int): PuzzleLayout {
            val grid = PuzzleGrid.forImage(imageWidth, imageHeight, targetPieces)
            val scale = LONG_SIDE / max(imageWidth, imageHeight)
            return PuzzleLayout(grid, imageWidth * scale, imageHeight * scale)
        }
    }
}
