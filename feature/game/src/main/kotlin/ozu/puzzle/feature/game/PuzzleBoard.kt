package ozu.puzzle.feature.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.toSize
import ozu.puzzle.core.designsystem.PuzzleBoardColors
import ozu.puzzle.core.engine.PieceGroup
import ozu.puzzle.core.engine.Point
import ozu.puzzle.core.engine.PuzzleState

/**
 * The board with all pieces. It is never mirrored, not even in right-to-left languages.
 *
 * Resting pieces and the moving group have their own layers. A drag moves only the second one, and zooming moves both
 * without drawing any piece again.
 */
@Composable
internal fun PuzzleBoard(
    puzzle: PuzzleState,
    pieces: PieceImages,
    controller: BoardController,
    modifier: Modifier = Modifier
) {
    val lifted = controller.lifted
    LaunchedEffect(lifted) { controller.settle() }
    LaunchedEffect(puzzle.isComplete) { if (puzzle.isComplete) controller.showFinishedPicture() }

    Box(
        modifier
            .clipToBounds()
            .background(PuzzleBoardColors.paper)
            .onSizeChanged { controller.onScreenSize(it.toSize()) }
            .pointerInput(controller) { detectBoardGestures(controller) }
    ) {
        val resting = remember(puzzle, lifted) { puzzle.groupsWithout(lifted?.pieces.orEmpty()) }
        Spacer(
            Modifier
                .fillMaxSize()
                .boardLayer(pieces, controller) { Point.Zero }
                .drawBehind { resting.forEach { drawGroup(it, pieces, RESTING_SHADOW) } }
        )
        if (lifted != null) {
            val group = remember(lifted) { PieceGroup(lifted.pieces, Point.Zero) }
            Spacer(
                Modifier
                    .fillMaxSize()
                    .boardLayer(pieces, controller) { controller.liftedOffset }
                    .drawBehind { drawGroup(group, pieces, if (lifted.isReleased) RESTING_SHADOW else LIFTED_SHADOW) }
            )
        }
    }
}

private fun PuzzleState.groupsWithout(pieces: Set<Int>): List<PieceGroup> =
    groups.map { it.copy(pieces = it.pieces - pieces) }.filter { it.pieces.isNotEmpty() }

/**
 * Lets the content draw in pixels of the piece images, moved by [shift] in board units. Camera and shift are read only
 * when the layer is placed on screen, so changing them does not draw the pieces again.
 */
private fun Modifier.boardLayer(pieces: PieceImages, controller: BoardController, shift: () -> Point) = graphicsLayer {
    val camera = controller.camera
    val current = shift()
    transformOrigin = TransformOrigin(0f, 0f)
    scaleX = camera.scale / pieces.pixelsPerUnit
    scaleY = scaleX
    translationX = camera.offset.x + current.x * camera.scale
    translationY = camera.offset.y + current.y * camera.scale
}

private val shadowTint = ColorFilter.tint(PuzzleBoardColors.pieceShadow)

/** Draws all shadows of a group first, so that no shadow falls on a joined piece. */
private fun DrawScope.drawGroup(group: PieceGroup, pieces: PieceImages, shadowDistance: Float) {
    val offset = Offset(group.offset.x, group.offset.y) * pieces.pixelsPerUnit
    val shadowShift = shadowDistance * pieces.pixelsPerUnit
    withTransform({
        translate(offset.x + shadowShift, offset.y + shadowShift)
        scale(PieceImages.SHADOW_SCALE.toFloat(), PieceImages.SHADOW_SCALE.toFloat(), pivot = Offset.Zero)
    }) {
        for (piece in group.pieces) {
            val shadow = pieces.shadows[piece]
            drawImage(shadow.image, shadow.topLeft, colorFilter = shadowTint)
        }
    }
    withTransform({ translate(offset.x, offset.y) }) {
        for (piece in group.pieces) {
            val face = pieces.faces[piece]
            drawImage(face.image, face.topLeft)
        }
    }
}

// How far the light from the top left moves the shadow, in board units.
private const val RESTING_SHADOW = 2f
private const val LIFTED_SHADOW = 7f
