package ozu.puzzle.core.engine

/** A cubic Bézier curve that continues from the end of the previous one. */
data class CubicCurve(val control1: Point, val control2: Point, val end: Point)

/** One side of a piece. Both pieces at this side use the same line, one of them [reversed]. */
data class CutLine(val start: Point, val curves: List<CubicCurve>) {
    val end: Point get() = curves.last().end

    fun reversed(): CutLine {
        val starts = listOf(start) + curves.map { it.end }
        val backwards =
            curves.indices.reversed().map { index ->
                CubicCurve(curves[index].control2, curves[index].control1, starts[index])
            }
        return CutLine(end, backwards)
    }

    companion object {
        /** A flat line on the border of the picture. It is a curve too, so callers handle a single type. */
        fun straight(start: Point, end: Point) = CutLine(start, listOf(CubicCurve(start, end, end)))
    }
}
