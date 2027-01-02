package ozu.puzzle.core.engine

/**
 * Shape of one tab. Sizes are fractions of the shorter piece side, so that tabs look the same on all four sides.
 *
 * @property center position along the edge, from 0 to 1
 * @property height how far the tab reaches out
 * @property neck half the width of the narrowest part
 * @property head how round the top of the tab is, as half the width of its flat part
 * @property outwards direction of the tab: down for a horizontal edge and left for a vertical one when true
 */
internal data class Joint(
    val center: Float,
    val height: Float,
    val neck: Float,
    val head: Float,
    val outwards: Boolean
) {
    /** Draws an edge from [start] to [end] with this joint. */
    fun cut(start: Point, end: Point, pieceSide: Float): CutLine {
        val edge = end - start
        val length = edge.x + edge.y // Edges are horizontal or vertical, so one of the two is 0.
        val along = Point(edge.x / length, edge.y / length)
        val side = if (outwards) pieceSide else -pieceSide

        // u runs along the edge from the centre of the joint, v points away from the edge.
        fun at(u: Float, v: Float): Point {
            val distance = center * length + u * pieceSide
            val offset = v * side
            return Point(
                start.x + along.x * distance - along.y * offset,
                start.y + along.y * distance + along.x * offset
            )
        }

        val neckHeight = height * NECK_HEIGHT
        val shoulder = neck - LEAN * neckHeight
        val cheekHeight = height * CHEEK_HEIGHT
        val cheek = neck + LEAN * (cheekHeight - neckHeight)
        val middle = Point(start.x + edge.x * center / 2, start.y + edge.y * center / 2)
        val middleAfter = Point(end.x - edge.x * (1 - center) / 2, end.y - edge.y * (1 - center) / 2)
        return CutLine(
            start,
            listOf(
                CubicCurve(middle, at(-shoulder, 0f), at(-neck, neckHeight)),
                CubicCurve(at(-cheek, cheekHeight), at(-head, height), at(0f, height)),
                CubicCurve(at(head, height), at(cheek, cheekHeight), at(neck, neckHeight)),
                CubicCurve(at(shoulder, 0f), middleAfter, end)
            )
        )
    }

    companion object {
        const val MIN_HEIGHT = 0.20f
        const val MAX_HEIGHT = 0.25f
        private const val MAX_SHIFT = 0.05f

        /** Where the neck is narrowest and where the head starts to close, as fractions of the height. */
        private const val NECK_HEIGHT = 0.22f
        private const val CHEEK_HEIGHT = 0.65f

        /** How far the sides of the tab lean outwards. The same value on both curves keeps the line smooth. */
        private const val LEAN = 0.9f

        fun random(random: SeededRandom) = Joint(
            center = random.nextFloat(0.5f - MAX_SHIFT, 0.5f + MAX_SHIFT),
            height = random.nextFloat(MIN_HEIGHT, MAX_HEIGHT),
            neck = random.nextFloat(0.065f, 0.08f),
            head = random.nextFloat(0.09f, 0.11f),
            outwards = random.nextBoolean()
        )
    }
}
