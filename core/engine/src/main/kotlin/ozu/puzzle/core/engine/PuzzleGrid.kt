package ozu.puzzle.core.engine

import kotlin.math.roundToInt
import kotlin.math.sqrt

/** Size of the grid that a picture is cut into. */
data class PuzzleGrid(val rows: Int, val columns: Int) {
    init {
        require(rows >= MIN_SIDE && columns >= MIN_SIDE) {
            "Grid must be at least ${MIN_SIDE}x$MIN_SIDE, was ${rows}x$columns"
        }
    }

    val pieceCount: Int get() = rows * columns

    fun rowOf(piece: Int): Int = piece / columns

    fun columnOf(piece: Int): Int = piece % columns

    /** Pieces that share an edge with [piece] in the finished picture. */
    fun neighboursOf(piece: Int): List<Int> = buildList {
        if (rowOf(piece) > 0) add(piece - columns)
        if (columnOf(piece) > 0) add(piece - 1)
        if (columnOf(piece) < columns - 1) add(piece + 1)
        if (rowOf(piece) < rows - 1) add(piece + columns)
    }

    companion object {
        const val MIN_SIDE = 2

        /**
         * Picks the grid closest to [targetPieces] that keeps pieces nearly square for the image ratio.
         * The real number may differ slightly, so show [pieceCount] to the player.
         */
        fun forImage(imageWidth: Int, imageHeight: Int, targetPieces: Int): PuzzleGrid {
            require(imageWidth > 0 && imageHeight > 0) { "Image size must be positive" }
            require(targetPieces >= MIN_SIDE * MIN_SIDE) { "Too few pieces: $targetPieces" }

            val aspectRatio = imageWidth.toDouble() / imageHeight
            val columns =
                sqrt(targetPieces * aspectRatio)
                    .roundToInt()
                    .coerceIn(MIN_SIDE, targetPieces / MIN_SIDE)
            val rows = (targetPieces.toDouble() / columns).roundToInt().coerceAtLeast(MIN_SIDE)
            return PuzzleGrid(rows, columns)
        }
    }
}
