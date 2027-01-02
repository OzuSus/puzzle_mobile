package ozu.puzzle.feature.game

import ozu.puzzle.core.engine.PuzzleCut
import ozu.puzzle.core.engine.PuzzleState

/** What the game screen shows. */
sealed interface GameUiState {
    data object Loading : GameUiState

    /** The picture could not be opened. */
    data object Error : GameUiState

    data class Playing internal constructor(
        internal val puzzle: PuzzleState,
        internal val cut: PuzzleCut,
        internal val pieces: PieceImages
    ) : GameUiState
}

/**
 * The player let go of a piece. Distances are in board units.
 *
 * @property maxSnapDistance largest distance at which the piece may snap, depending on the zoom level
 */
data class PieceRelease(val piece: Int, val distanceX: Float, val distanceY: Float, val maxSnapDistance: Float)
