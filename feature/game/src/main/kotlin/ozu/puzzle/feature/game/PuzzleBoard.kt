package ozu.puzzle.feature.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.toSize
import ozu.puzzle.core.designsystem.PuzzleBoardColors
import ozu.puzzle.core.engine.PieceGroup
import ozu.puzzle.core.engine.PuzzleState

/** The board with all pieces. It is never mirrored, not even in right-to-left languages. */
@Composable
internal fun PuzzleBoard(puzzle: PuzzleState, pieces: PieceImages, modifier: Modifier = Modifier) {
    var screen by remember { mutableStateOf(Size.Zero) }
    Box(
        modifier
            .clipToBounds()
            .background(PuzzleBoardColors.paper)
            .onSizeChanged { screen = it.toSize() }
    ) {
        Spacer(
            Modifier
                .fillMaxSize()
                .boardLayer(pieces) { BoardCamera.fit(puzzle.board, screen) }
                .drawBehind { puzzle.groups.forEach { drawGroup(it, pieces) } }
        )
    }
}

/**
 * Lets the content draw in pixels of the piece images. The camera is read only when the layer is placed on screen, so
 * moving it does not draw the pieces again.
 */
private fun Modifier.boardLayer(pieces: PieceImages, camera: () -> BoardCamera) = graphicsLayer {
    val current = camera()
    transformOrigin = TransformOrigin(0f, 0f)
    scaleX = current.scale / pieces.pixelsPerUnit
    scaleY = scaleX
    translationX = current.offset.x
    translationY = current.offset.y
}

private val shadowTint = ColorFilter.tint(PuzzleBoardColors.pieceShadow)

/** Draws all shadows of a group first, so that no shadow falls on a joined piece. */
private fun DrawScope.drawGroup(group: PieceGroup, pieces: PieceImages) {
    val offset = Offset(group.offset.x, group.offset.y) * pieces.pixelsPerUnit
    val shadowShift = SHADOW_DISTANCE * pieces.pixelsPerUnit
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

/** How far the light from the top left moves the shadow, in board units. */
private const val SHADOW_DISTANCE = 2f
