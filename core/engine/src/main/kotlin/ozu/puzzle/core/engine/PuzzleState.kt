package ozu.puzzle.core.engine

import kotlin.math.abs
import kotlin.math.max

/**
 * Pieces that are joined and move as one. A loose piece is a group of one.
 *
 * @property offset distance of the group from its place in the finished picture. Two groups fit together exactly when
 * their offsets are equal.
 */
data class PieceGroup(val pieces: Set<Int>, val offset: Point)

/**
 * A game in progress. Every change returns a new state.
 *
 * @property groups all groups in drawing order, the last one on top
 */
data class PuzzleState(val layout: PuzzleLayout, val board: BoardSize, val groups: List<PieceGroup>) {
    fun groupOf(piece: Int): PieceGroup = groups.first { piece in it.pieces }

    /** Top left corner of [piece] on the board, without its tabs. */
    fun positionOf(piece: Int): Point = layout.homeOf(piece) + groupOf(piece).offset

    /**
     * The piece that a touch at [point] selects, or null for an empty area.
     *
     * The shape decides first, so that visible pieces can be picked precisely. Otherwise the nearest piece with the
     * point inside its touch area is used, which is at least [minTouchSize] wide and high.
     */
    fun pieceAt(point: Point, cut: PuzzleCut, minTouchSize: Float): Int? {
        for (group in groups.asReversed()) {
            val inPicture = point - group.offset
            group.pieces.firstOrNull { cut.outlineOf(it).contains(inPicture) }?.let { return it }
        }

        val reachX = max(layout.pieceWidth, minTouchSize) / 2
        val reachY = max(layout.pieceHeight, minTouchSize) / 2
        var nearest: Int? = null
        var nearestDistance = Float.MAX_VALUE
        for (group in groups.asReversed()) {
            for (piece in group.pieces) {
                val toCenter = point - (layout.homeOf(piece) + group.offset + layout.pieceCenter)
                val distance = toCenter.length
                if (abs(toCenter.x) <= reachX && abs(toCenter.y) <= reachY && distance < nearestDistance) {
                    nearest = piece
                    nearestDistance = distance
                }
            }
        }
        return nearest
    }

    /** Draws the group of [piece] above all others. Call this when a drag starts. */
    fun bringToFront(piece: Int): PuzzleState {
        val group = groupOf(piece)
        return copy(groups = groups - group + group)
    }

    /** Moves the whole group of [piece]. It may leave the board until it is released. */
    fun moveBy(piece: Int, distance: Point): PuzzleState = replace(groupOf(piece)) {
        it.copy(offset = it.offset + distance)
    }

    /** Ends a drag. A group outside the board returns to just inside its edge. */
    fun release(piece: Int): PuzzleState = replace(groupOf(piece), ::keepInside)

    private fun replace(group: PieceGroup, change: (PieceGroup) -> PieceGroup) =
        copy(groups = groups.map { if (it === group) change(it) else it })

    private fun keepInside(group: PieceGroup): PieceGroup {
        val rows = group.pieces.map(layout.grid::rowOf)
        val columns = group.pieces.map(layout.grid::columnOf)
        val room = layout.jointRoom
        val minX = room - columns.min() * layout.pieceWidth
        val minY = room - rows.min() * layout.pieceHeight
        val maxX = board.width - room - (columns.max() + 1) * layout.pieceWidth
        val maxY = board.height - room - (rows.max() + 1) * layout.pieceHeight
        return group.copy(offset = Point(group.offset.x.coerceIn(minX, maxX), group.offset.y.coerceIn(minY, maxY)))
    }
}
