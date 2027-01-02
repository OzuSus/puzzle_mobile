package ozu.puzzle.feature.game

import androidx.compose.animation.core.AnimationVector2D
import androidx.compose.animation.core.TwoWayConverter
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.tween
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import ozu.puzzle.core.engine.Point
import ozu.puzzle.core.engine.PuzzleCut
import ozu.puzzle.core.engine.PuzzleState

/**
 * A group that is drawn apart from the others, because it follows the finger or glides to its place.
 *
 * @property piece the piece under the finger
 * @property pieces all pieces that move. After a release they can belong to a larger group.
 */
internal data class LiftedGroup(val piece: Int, val pieces: Set<Int>, val isReleased: Boolean = false)

/**
 * Turns gestures into camera movements and piece releases.
 *
 * The position of a dragged group changes with every frame, so it stays here. The game state changes only on release.
 *
 * @param density pixels per dp
 */
internal class BoardController(
    initialPuzzle: PuzzleState,
    private val cut: PuzzleCut,
    private val density: Float,
    private val scope: CoroutineScope,
    private val onRelease: (PieceRelease) -> Unit
) : BoardGestureListener {
    /** The latest state of the game. */
    var puzzle by mutableStateOf(initialPuzzle)

    var camera by mutableStateOf(BoardCamera(scale = 1f, offset = Offset.Zero))
        private set

    var lifted by mutableStateOf<LiftedGroup?>(null)
        private set

    /** Where [lifted] is drawn, as the distance from its place in the finished picture. */
    var liftedOffset by mutableStateOf(Point.Zero)
        private set

    private var limits by mutableStateOf(CameraLimits(initialPuzzle.board, Size(1f, 1f), maxScale = 1f))
    private var cameraAnimation: Job? = null

    /** False while the whole board is visible, because showing it again would do nothing. */
    val canShowWholeBoard by derivedStateOf { camera.scale > limits.wholeBoard.scale * ZOOM_TOLERANCE }

    /** Call this when the size of the board on screen changes, for example after a rotation. */
    fun onScreenSize(screen: Size) {
        if (screen.isEmpty()) return
        limits = CameraLimits(puzzle.board, screen, MAX_PIECE_SIDE_DP * density / puzzle.layout.pieceSide)
        cameraAnimation?.cancel()
        camera = if (puzzle.isComplete) finishedPicture() else limits.wholeBoard
    }

    fun showWholeBoard() = moveCameraTo(limits.wholeBoard)

    fun showFinishedPicture() = moveCameraTo(finishedPicture())

    private fun finishedPicture(): BoardCamera {
        val layout = puzzle.layout
        return limits.show(puzzle.groups.single().offset, layout.pictureWidth, layout.pictureHeight)
    }

    private fun moveCameraTo(target: BoardCamera) {
        val start = camera
        cameraAnimation?.cancel()
        cameraAnimation =
            scope.launch {
                animate(0f, 1f, animationSpec = tween(FIT_MILLIS)) { fraction, _ ->
                    camera = BoardCamera.lerp(start, target, fraction)
                }
            }
    }

    /** Lets the released group glide from the finger to its final place. */
    suspend fun settle() {
        val group = lifted?.takeIf { it.isReleased } ?: return
        val target = puzzle.groupOf(group.piece).offset
        animate(PointConverter, liftedOffset, target, animationSpec = tween(SNAP_MILLIS)) { value, _ ->
            liftedOffset = value
        }
        lifted = null
    }

    override fun isPieceAt(position: Offset) = pieceAt(position) != null

    override fun onDragStart(position: Offset) {
        cameraAnimation?.cancel()
        val piece = pieceAt(position) ?: return
        val group = puzzle.groupOf(piece)
        liftedOffset = group.offset
        lifted = LiftedGroup(piece, group.pieces)
    }

    override fun onDrag(distance: Offset) {
        liftedOffset += Point(distance.x / camera.scale, distance.y / camera.scale)
    }

    override fun onDragEnd() {
        val group = lifted?.takeIf { !it.isReleased } ?: return
        lifted = group.copy(isReleased = true)
        val distance = liftedOffset - puzzle.groupOf(group.piece).offset
        onRelease(PieceRelease(group.piece, distance.x, distance.y, MAX_SNAP_DP * density / camera.scale))
    }

    override fun onMoveCamera(pan: Offset, zoom: Float, focus: Offset) {
        cameraAnimation?.cancel()
        camera = limits.move(camera, pan, zoom, focus)
    }

    override fun onDoubleTapEmptyArea() = showWholeBoard()

    private fun pieceAt(position: Offset) =
        puzzle.pieceAt(camera.toBoard(position), cut, minTouchSize = MIN_TOUCH_DP * density / camera.scale)

    private companion object {
        // See docs/GAME_DESIGN.md.
        const val MIN_TOUCH_DP = 48f
        const val MAX_SNAP_DP = 24f

        /** At the largest zoom a piece is this wide, whatever the number of pieces is. */
        const val MAX_PIECE_SIDE_DP = 160f

        /** Ignores a zoom that is too small to see. */
        const val ZOOM_TOLERANCE = 1.01f

        // See docs/UI.md, Motion.
        const val SNAP_MILLIS = 120
        const val FIT_MILLIS = 200

        val PointConverter =
            TwoWayConverter<Point, AnimationVector2D>({ AnimationVector2D(it.x, it.y) }, { Point(it.v1, it.v2) })
    }
}
