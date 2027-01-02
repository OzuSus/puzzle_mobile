package ozu.puzzle.feature.game

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateCentroid
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.positionChange

/** What the fingers on the board want. Positions are in pixels on screen. */
internal interface BoardGestureListener {
    /** Returns whether there is a piece that can be dragged. */
    fun isPieceAt(position: Offset): Boolean

    fun onDragStart(position: Offset)

    fun onDrag(distance: Offset)

    /** Follows every [onDragStart], also when the system takes the touch away. */
    fun onDragEnd()

    fun onMoveCamera(pan: Offset, zoom: Float, focus: Offset)

    fun onDoubleTapEmptyArea()
}

private enum class Mode { Undecided, DragPiece, MoveCamera }

/**
 * One finger drags a piece, or the board when it starts on an empty area. A second finger always means zooming: it puts
 * down a dragged piece, and no piece is picked up until all fingers have left the screen.
 */
internal suspend fun PointerInputScope.detectBoardGestures(listener: BoardGestureListener) {
    var previousTap: PointerInputChange? = null

    awaitEachGesture {
        val down = awaitFirstDown()
        val startsOnPiece = listener.isPieceAt(down.position)
        var mode = Mode.Undecided
        var last = down
        try {
            do {
                val event = awaitPointerEvent()
                val fingers = event.changes.count { it.pressed }
                last = event.changes.firstOrNull { it.id == down.id } ?: last

                if (fingers > 1) {
                    if (mode == Mode.DragPiece) listener.onDragEnd()
                    mode = Mode.MoveCamera
                }
                when (mode) {
                    Mode.Undecided -> {
                        val distance = last.position - down.position
                        if (distance.getDistance() > viewConfiguration.touchSlop) {
                            if (startsOnPiece) {
                                mode = Mode.DragPiece
                                listener.onDragStart(down.position)
                                // Includes the first few pixels, so that the piece stays under the finger.
                                listener.onDrag(distance)
                            } else {
                                mode = Mode.MoveCamera
                                listener.onMoveCamera(distance, zoom = 1f, focus = down.position)
                            }
                        }
                    }

                    Mode.DragPiece -> listener.onDrag(last.positionChange())

                    Mode.MoveCamera -> {
                        val focus = event.calculateCentroid(useCurrent = false)
                        if (focus != Offset.Unspecified) {
                            listener.onMoveCamera(event.calculatePan(), event.calculateZoom(), focus)
                        }
                    }
                }
                event.changes.forEach { it.consume() }
            } while (fingers > 0)
        } finally {
            if (mode == Mode.DragPiece) listener.onDragEnd()
        }

        val isTap = mode == Mode.Undecided && !startsOnPiece
        val isDoubleTap = isTap && previousTap?.let { isDoubleTap(it, down) } == true
        if (isDoubleTap) listener.onDoubleTapEmptyArea()
        previousTap = last.takeIf { isTap && !isDoubleTap }
    }
}

private fun PointerInputScope.isDoubleTap(first: PointerInputChange, second: PointerInputChange) =
    second.uptimeMillis - first.uptimeMillis <= viewConfiguration.doubleTapTimeoutMillis &&
        (second.position - first.position).getDistance() <= viewConfiguration.minimumTouchTargetSize.toSize().width
