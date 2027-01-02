package ozu.puzzle.core.engine

/**
 * All cut lines of a picture. The same [layout] and [seed] always give the same pieces, so only the seed is saved.
 */
class PuzzleCut(val layout: PuzzleLayout, val seed: Long) {
    private val outlines: List<PieceOutline>

    init {
        val grid = layout.grid
        val random = SeededRandom(seed)

        fun corner(row: Int, column: Int) = Point(column * layout.pieceWidth, row * layout.pieceHeight)

        fun cut(start: Point, end: Point, isBorder: Boolean) =
            if (isBorder) CutLine.straight(start, end) else Joint.random(random).cut(start, end, layout.pieceSide)

        // Every line is cut once and then shared by both pieces, so a tab always fits its socket.
        val horizontal =
            List(grid.rows + 1) { row ->
                List(grid.columns) { column ->
                    cut(corner(row, column), corner(row, column + 1), isBorder = row == 0 || row == grid.rows)
                }
            }
        val vertical =
            List(grid.rows) { row ->
                List(grid.columns + 1) { column ->
                    cut(corner(row, column), corner(row + 1, column), isBorder = column == 0 || column == grid.columns)
                }
            }

        outlines =
            List(grid.pieceCount) { piece ->
                val row = grid.rowOf(piece)
                val column = grid.columnOf(piece)
                PieceOutline(
                    top = horizontal[row][column],
                    right = vertical[row][column + 1],
                    bottom = horizontal[row + 1][column].reversed(),
                    left = vertical[row][column].reversed()
                )
            }
    }

    /** Shape of [piece] at its place in the finished picture. */
    fun outlineOf(piece: Int): PieceOutline = outlines[piece]
}
