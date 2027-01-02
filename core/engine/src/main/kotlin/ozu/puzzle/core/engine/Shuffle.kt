package ozu.puzzle.core.engine

import kotlin.math.ceil
import kotlin.math.sqrt

/** Starts a game with all pieces loose and spread over the board. The same [seed] gives the same positions. */
fun shuffledPuzzle(layout: PuzzleLayout, board: BoardSize, seed: Long): PuzzleState {
    val offsets = Shuffle(layout, board, SeededRandom(seed.inv())).offsets()
    return PuzzleState(layout, board, offsets.mapIndexed { piece, offset -> PieceGroup(setOf(piece), offset) })
}

/** Divides the board into slots, puts one piece into each, and moves pieces that start too close to a neighbour. */
private class Shuffle(private val layout: PuzzleLayout, board: BoardSize, private val random: SeededRandom) {
    private val room = layout.jointRoom
    private val width = board.width - 2 * room
    private val height = board.height - 2 * room
    private val count = layout.grid.pieceCount

    // Slots have about the same shape as the pieces.
    private val slotColumns =
        ceil(sqrt(count * (width / layout.pieceWidth) / (height / layout.pieceHeight))).toInt().coerceAtLeast(1)
    private val slotRows = (count + slotColumns - 1) / slotColumns
    private val slotWidth = width / slotColumns
    private val slotHeight = height / slotRows

    /** The slot at index n holds piece n. Indexes after the last piece are empty slots. */
    private val slots = MutableList(slotColumns * slotRows) { it }
    private val positions = MutableList(count) { Point.Zero }

    fun offsets(): List<Point> {
        for (index in slots.lastIndex downTo 1) swap(index, random.nextInt(index + 1))
        for (piece in 0 until count) positions[piece] = randomPosition(slots[piece])

        // Each swap has a good chance to solve a conflict, because most slots are far from the neighbours.
        while (true) {
            val piece = (0 until count).firstOrNull(::isNearNeighbour) ?: break
            val other = random.nextInt(slots.size)
            swap(piece, other)
            positions[piece] = randomPosition(slots[piece])
            if (other < count) positions[other] = randomPosition(slots[other])
        }
        return List(count, ::offsetOf)
    }

    private fun offsetOf(piece: Int) = positions[piece] - layout.homeOf(piece)

    private fun isNearNeighbour(piece: Int) = layout.grid.neighboursOf(piece).any {
        (offsetOf(piece) - offsetOf(it)).length < layout.pieceSide * MIN_DISTANCE
    }

    private fun swap(a: Int, b: Int) {
        slots[a] = slots[b].also { slots[b] = slots[a] }
    }

    private fun randomPosition(slot: Int): Point {
        val freeX = (slotWidth - layout.pieceWidth).coerceAtLeast(0f)
        val freeY = (slotHeight - layout.pieceHeight).coerceAtLeast(0f)
        val x = room + slot % slotColumns * slotWidth + freeX * random.nextFloat()
        val y = room + slot / slotColumns * slotHeight + freeY * random.nextFloat()
        return Point(
            x.coerceAtMost(room + width - layout.pieceWidth),
            y.coerceAtMost(room + height - layout.pieceHeight)
        )
    }

    private companion object {
        /** Twice the largest snapping distance, as a fraction of the piece side. */
        const val MIN_DISTANCE = 2 * PuzzleLayout.SNAP_LIMIT
    }
}
