package ozu.puzzle.core.designsystem

import androidx.compose.ui.graphics.Color

/**
 * Colours of the board. They do not depend on the light or dark theme, because the picture decides which background
 * works best.
 */
object PuzzleBoardColors {
    val paper = Color(0xFFE9E3D3)
    val pieceShadow = Color(0x66000000)

    /** Thin lines along the edge of a piece, lit from the top left. */
    val pieceHighlight = Color(0x80FFFFFF)
    val pieceShade = Color(0x73000000)
}
