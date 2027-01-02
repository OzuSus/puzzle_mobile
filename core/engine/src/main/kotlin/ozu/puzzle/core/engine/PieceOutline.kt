package ozu.puzzle.core.engine

/** The closed shape of a piece, clockwise from its top left corner, at its place in the finished picture. */
data class PieceOutline(val top: CutLine, val right: CutLine, val bottom: CutLine, val left: CutLine) {
    val start: Point get() = top.start
    val curves: List<CubicCurve> get() = top.curves + right.curves + bottom.curves + left.curves
}
