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

    /** From 0 at the start to 1 when all pieces are joined. */
    val progress: Float
        get() = (layout.grid.pieceCount - groups.size) / (layout.grid.pieceCount - 1).toFloat()

    val isComplete: Boolean get() = groups.size == 1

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

    /**
     * Ends the drag of [piece]: joins its group with every neighbour that is at most [snapLimit] away from the right
     * place. A group outside the board returns to just inside its edge.
     *
     * Only neighbours of the released group are checked. Two groups that stand still never join by themselves.
     */
    fun release(piece: Int, snapLimit: Float): ReleaseResult {
        var state = this
        do {
            val before = state
            state = state.joinNeighbours(piece, snapLimit)
            // Moving a group inside may bring it close to another neighbour, so both steps repeat until nothing changes.
            state = state.replace(state.groupOf(piece), state::keepInside)
        } while (state != before)
        return ReleaseResult(state.belowSmallerGroups(piece), joinedGroups = groups.size - state.groups.size)
    }

    private fun joinNeighbours(piece: Int, snapLimit: Float): PuzzleState {
        var state = this
        while (true) {
            val released = state.groupOf(piece)
            val target = state.nearestFit(released, snapLimit) ?: return state
            // The group that stands still keeps its place.
            val joined = PieceGroup(released.pieces + target.pieces, target.offset)
            state = state.copy(groups = state.groups - target).replace(released) { joined }
        }
    }

    /** The closest group that fits to [released]. The larger one wins a tie, so the order of pieces plays no role. */
    private fun nearestFit(released: PieceGroup, snapLimit: Float): PieceGroup? {
        val neighbours = released.pieces.flatMapTo(HashSet(), layout.grid::neighboursOf) - released.pieces
        return groups
            .filter { group -> group !== released && group.pieces.any { it in neighbours } }
            .filter { (it.offset - released.offset).length <= snapLimit }
            .minWithOrNull(compareBy({ (it.offset - released.offset).length }, { -it.pieces.size }))
    }

    /** Keeps large groups at the back, so that they never hide loose pieces. */
    private fun belowSmallerGroups(piece: Int): PuzzleState {
        val group = groupOf(piece)
        val (larger, smaller) = (groups - group).partition { it.pieces.size >= group.pieces.size }
        return copy(groups = larger + group + smaller)
    }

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

/** What happened when a piece was released. */
data class ReleaseResult(val state: PuzzleState, val joinedGroups: Int) {
    /** True only for the release that finished the puzzle. Dragging the finished picture does not complete it again. */
    val isCompletion: Boolean get() = joinedGroups > 0 && state.isComplete
}
