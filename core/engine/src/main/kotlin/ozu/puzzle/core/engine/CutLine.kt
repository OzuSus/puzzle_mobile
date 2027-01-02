package ozu.puzzle.core.engine

/** A cubic Bézier curve that continues from the end of the previous one. */
data class CubicCurve(val control1: Point, val control2: Point, val end: Point) {
    internal fun pointAt(start: Point, t: Float): Point {
        val s = 1 - t

        fun mix(a: Float, b: Float, c: Float, d: Float) =
            s * s * s * a + 3 * s * s * t * b + 3 * s * t * t * c + t * t * t * d
        return Point(
            mix(start.x, control1.x, control2.x, end.x),
            mix(start.y, control1.y, control2.y, end.y)
        )
    }
}

/** One side of a piece. Both pieces at this side use the same line, one of them [reversed]. */
data class CutLine(val start: Point, val curves: List<CubicCurve>) {
    val end: Point get() = curves.last().end

    /** Points along the line, including both ends, with [steps] straight parts per curve. */
    internal fun sample(steps: Int): List<Point> {
        var from = start
        return listOf(start) +
            curves.flatMap { curve ->
                val origin = from
                from = curve.end
                (1..steps).map { curve.pointAt(origin, it / steps.toFloat()) }
            }
    }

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
