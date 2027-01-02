package ozu.puzzle.feature.game

import android.app.Application
import android.os.SystemClock
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlin.random.Random
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ozu.puzzle.core.engine.BoardSize
import ozu.puzzle.core.engine.Point
import ozu.puzzle.core.engine.PuzzleCut
import ozu.puzzle.core.engine.PuzzleLayout
import ozu.puzzle.core.engine.shuffledPuzzle

/** Holds the current game, so that it survives rotating the screen and going back to the home screen. */
class GameViewModel(application: Application) : AndroidViewModel(application) {
    var uiState: GameUiState by mutableStateOf(GameUiState.Loading)
        private set

    private var isStarting = false

    /**
     * Starts a game unless there is one already. The board takes the shape of the screen, given as width / height.
     *
     * @param seed decides the shape and the place of all pieces
     */
    fun start(screenAspectRatio: Float, seed: Long = Random.nextLong()) {
        if (isStarting || uiState is GameUiState.Playing) return
        isStarting = true
        uiState = GameUiState.Loading
        viewModelScope.launch {
            uiState = withContext(Dispatchers.Default) { createGame(screenAspectRatio, seed) }
            isStarting = false
        }
    }

    /** Call this when the player wants to play. A finished puzzle makes room for a new one, a started one goes on. */
    fun onPlay() {
        val game = uiState as? GameUiState.Playing ?: return
        if (game.puzzle.isComplete) uiState = GameUiState.Loading
    }

    fun release(release: PieceRelease) {
        val game = uiState as? GameUiState.Playing ?: return
        val result =
            game.puzzle
                .moveBy(release.piece, Point(release.distanceX, release.distanceY))
                .release(release.piece, game.puzzle.layout.snapLimit(release.maxSnapDistance))
        uiState = game.copy(puzzle = result.state)
    }

    private fun createGame(screenAspectRatio: Float, seed: Long): GameUiState = try {
        val startTime = SystemClock.elapsedRealtime()
        val picture =
            checkNotNull(getApplication<Application>().resources.decodePicture(PuzzlePicture.MountainLake.image))
        val layout = PuzzleLayout.forImage(picture.width, picture.height, TARGET_PIECES)
        val cut = PuzzleCut(layout, seed)
        val pieces = PieceImages.cut(picture, cut)
        picture.recycle()
        val puzzle = shuffledPuzzle(layout, BoardSize.forPicture(layout, screenAspectRatio), seed)
        // Needed to compare devices, see docs/PERFORMANCE.md.
        Log.i(TAG, "Created ${layout.grid.pieceCount} pieces in ${SystemClock.elapsedRealtime() - startTime} ms")
        GameUiState.Playing(puzzle, cut, pieces)
    } catch (e: IllegalStateException) {
        Log.e(TAG, "Picture cannot be decoded", e)
        GameUiState.Error
    } catch (e: OutOfMemoryError) {
        // Pictures are by far the largest objects of the app. Trying again can work once other apps are closed.
        Log.e(TAG, "Not enough memory for the picture", e)
        GameUiState.Error
    }

    private companion object {
        const val TAG = "GameViewModel"

        /** The player chooses this in phase 3. */
        const val TARGET_PIECES = 24
    }
}
