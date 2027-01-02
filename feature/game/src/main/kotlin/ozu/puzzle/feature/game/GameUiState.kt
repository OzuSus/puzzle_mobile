package ozu.puzzle.feature.game

import ozu.puzzle.core.engine.PuzzleCut
import ozu.puzzle.core.engine.PuzzleState

/** What the game screen shows. */
sealed interface GameUiState {
    data object Loading : GameUiState

    /** The picture could not be opened. */
    data object Error : GameUiState

    class Playing internal constructor(
        internal val puzzle: PuzzleState,
        internal val cut: PuzzleCut,
        internal val pieces: PieceImages
    ) : GameUiState
}
