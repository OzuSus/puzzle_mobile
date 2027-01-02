package ozu.puzzle.core.engine

import kotlin.math.hypot

/** A position or a distance in board units. See [PuzzleLayout]. */
data class Point(val x: Float, val y: Float) {
    val length: Float get() = hypot(x, y)

    operator fun plus(other: Point) = Point(x + other.x, y + other.y)

    operator fun minus(other: Point) = Point(x - other.x, y - other.y)

    companion object {
        val Zero = Point(0f, 0f)
    }
}
