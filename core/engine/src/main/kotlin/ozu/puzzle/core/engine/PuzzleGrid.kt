package ozu.puzzle.core.engine

import kotlin.math.roundToInt
import kotlin.math.sqrt

/** Kích thước lưới cắt ảnh. */
data class PuzzleGrid(val rows: Int, val columns: Int) {
    init {
        require(rows >= MIN_SIDE && columns >= MIN_SIDE) {
            "Grid must be at least ${MIN_SIDE}x$MIN_SIDE, was ${rows}x$columns"
        }
    }

    val pieceCount: Int get() = rows * columns

    companion object {
        const val MIN_SIDE = 2

        /**
         * Chọn lưới gần [targetPieces] mảnh nhất mà mảnh vẫn gần vuông theo tỷ lệ ảnh.
         * Số mảnh thực tế có thể lệch một chút, hãy hiển thị [pieceCount] cho người chơi.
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
