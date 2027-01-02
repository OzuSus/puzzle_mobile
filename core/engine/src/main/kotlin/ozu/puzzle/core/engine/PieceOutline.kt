package ozu.puzzle.core.engine

/** The closed shape of a piece, clockwise from its top left corner, at its place in the finished picture. */
data class PieceOutline(val top: CutLine, val right: CutLine, val bottom: CutLine, val left: CutLine) {
    val start: Point get() = top.start
    val curves: List<CubicCurve> get() = top.curves + right.curves + bottom.curves + left.curves

    private val corners: List<Point> by lazy { listOf(top, right, bottom, left).flatMap { it.sample(STEPS) } }

    /** Whether [point] is on the piece, including its tabs and without its sockets. */
    fun contains(point: Point): Boolean {
        // Counts how often a line from the point to the right crosses the outline. Odd means inside.
        var inside = false
        var previous = corners.last()
        for (corner in corners) {
            if ((corner.y > point.y) != (previous.y > point.y)) {
                val crossing =
                    corner.x + (previous.x - corner.x) * (point.y - corner.y) / (previous.y - corner.y)
                if (point.x < crossing) inside = !inside
            }
            previous = corner
        }
        return inside
    }

    private companion object {
        /** Straight parts per curve. Enough to follow a tab more precisely than a finger can touch. */
        const val STEPS = 8
    }
}
