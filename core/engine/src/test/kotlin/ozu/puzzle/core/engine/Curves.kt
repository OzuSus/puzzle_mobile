package ozu.puzzle.core.engine

/** Points along the line, close enough together to measure it. */
internal fun CutLine.sample(steps: Int = 20): List<Point> {
    var from = start
    return listOf(start) +
        curves.flatMap { curve ->
            val origin = from
            from = curve.end
            (1..steps).map { curve.pointAt(origin, it / steps.toFloat()) }
        }
}

private fun CubicCurve.pointAt(start: Point, t: Float): Point {
    val s = 1 - t

    fun mix(a: Float, b: Float, c: Float, d: Float) =
        s * s * s * a + 3 * s * s * t * b + 3 * s * t * t * c + t * t * t * d
    return Point(
        mix(start.x, control1.x, control2.x, end.x),
        mix(start.y, control1.y, control2.y, end.y)
    )
}
