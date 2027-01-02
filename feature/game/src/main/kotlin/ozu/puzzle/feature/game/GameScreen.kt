package ozu.puzzle.feature.game

import android.graphics.Bitmap
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import java.math.RoundingMode
import java.text.NumberFormat
import ozu.puzzle.core.designsystem.PuzzleSpacing
import ozu.puzzle.core.designsystem.PuzzleTheme
import ozu.puzzle.core.designsystem.R as DesignR
import ozu.puzzle.core.engine.BoardSize
import ozu.puzzle.core.engine.PieceGroup
import ozu.puzzle.core.engine.Point
import ozu.puzzle.core.engine.PuzzleCut
import ozu.puzzle.core.engine.PuzzleLayout
import ozu.puzzle.core.engine.PuzzleState
import ozu.puzzle.core.engine.shuffledPuzzle

/**
 * @param onStart called with the width / height of the board area once it is known, and again to retry after an error
 */
@Composable
fun GameScreen(
    uiState: GameUiState,
    onStart: (screenAspectRatio: Float) -> Unit,
    onRelease: (PieceRelease) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(Modifier.safeDrawingPadding()) {
            val game = uiState as? GameUiState.Playing
            val controller = game?.let { rememberBoardController(it, onRelease) }
            GameTopBar(progress = game?.puzzle?.progress, onBack = onBack)

            var aspectRatio by remember { mutableFloatStateOf(1f) }
            Box(
                modifier =
                Modifier.fillMaxWidth().weight(1f).onSizeChanged {
                    if (it.width > 0 && it.height > 0) {
                        aspectRatio = it.width / it.height.toFloat()
                        onStart(aspectRatio)
                    }
                },
                contentAlignment = Alignment.Center
            ) {
                when (uiState) {
                    GameUiState.Loading -> CircularProgressIndicator()

                    GameUiState.Error -> LoadError(onRetry = { onStart(aspectRatio) })

                    is GameUiState.Playing -> if (controller != null) {
                        val title = stringResource(PuzzlePicture.MountainLake.title)
                        PuzzleBoard(
                            puzzle = uiState.puzzle,
                            pieces = uiState.pieces,
                            controller = controller,
                            modifier = Modifier.fillMaxSize().semantics { contentDescription = title }
                        )
                    }
                }
            }
            // Always takes the same space, because the board starts with the shape of the remaining area.
            Box(
                modifier = Modifier.fillMaxWidth().heightIn(min = toolsHeight),
                contentAlignment = Alignment.Center
            ) {
                if (game != null && controller != null) {
                    if (game.puzzle.isComplete) CompletedMessage() else GameTools(controller)
                }
            }
        }
    }
}

private val toolsHeight = PuzzleSpacing.xxl + PuzzleSpacing.xs

/** Keeps the zoom level and the dragged piece as long as the same game is on screen. */
@Composable
private fun rememberBoardController(game: GameUiState.Playing, onRelease: (PieceRelease) -> Unit): BoardController {
    val density = LocalDensity.current.density
    val scope = rememberCoroutineScope()
    val currentOnRelease by rememberUpdatedState(onRelease)
    val controller =
        remember(game.cut, density) {
            BoardController(game.puzzle, game.cut, density, scope, onRelease = { currentOnRelease(it) })
        }
    SideEffect { controller.puzzle = game.puzzle }
    return controller
}

/** Takes the place of the tools, so that nothing covers the finished picture. */
@Composable
private fun CompletedMessage() {
    Text(
        text = stringResource(R.string.game_completed),
        // Screen readers announce the message as soon as it appears.
        modifier =
        Modifier
            .padding(horizontal = PuzzleSpacing.md)
            .semantics { liveRegion = LiveRegionMode.Polite },
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.primary,
        textAlign = TextAlign.Center
    )
}

/** Tools for the board, within reach of the thumb. */
@Composable
private fun GameTools(controller: BoardController) {
    TextButton(onClick = controller::showWholeBoard, enabled = controller.canShowWholeBoard) {
        Icon(painterResource(DesignR.drawable.ic_fit_board_24), contentDescription = null)
        Spacer(Modifier.width(PuzzleSpacing.xs))
        Text(stringResource(R.string.game_fit_board))
    }
}

@Composable
private fun GameTopBar(progress: Float?, onBack: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack) {
            Icon(painterResource(DesignR.drawable.ic_back_24), stringResource(R.string.game_back))
        }
        if (progress != null) {
            val locale = LocalConfiguration.current.locales[0]
            val percent =
                remember(locale) {
                    // Rounding up would show 100% before the last piece is in place.
                    NumberFormat.getPercentInstance(locale).apply { roundingMode = RoundingMode.DOWN }
                }
            Text(
                text = percent.format(progress),
                modifier = Modifier.padding(horizontal = PuzzleSpacing.xs),
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
private fun LoadError(onRetry: () -> Unit) {
    Column(
        modifier = Modifier.padding(PuzzleSpacing.lg),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(PuzzleSpacing.md)
    ) {
        Text(
            text = stringResource(R.string.game_load_error),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Button(onClick = onRetry) { Text(stringResource(R.string.game_retry)) }
    }
}

@Preview
@Composable
private fun GameScreenLoadingPreview() {
    PuzzleTheme { GameScreen(GameUiState.Loading, onStart = {}, onRelease = {}, onBack = {}) }
}

@Preview
@Composable
private fun GameScreenErrorPreview() {
    PuzzleTheme { GameScreen(GameUiState.Error, onStart = {}, onRelease = {}, onBack = {}) }
}

@Preview
@Composable
private fun GameScreenPlayingPreview() {
    PuzzleTheme { GameScreen(previewGame(isComplete = false), onStart = {}, onRelease = {}, onBack = {}) }
}

@Preview
@Composable
private fun GameScreenCompletedPreview() {
    PuzzleTheme { GameScreen(previewGame(isComplete = true), onStart = {}, onRelease = {}, onBack = {}) }
}

/** A small plain picture, because previews cannot wait for a real one. */
@Composable
private fun previewGame(isComplete: Boolean): GameUiState {
    val color = MaterialTheme.colorScheme.primaryContainer.toArgb()
    return remember(isComplete, color) {
        val picture = Bitmap.createBitmap(600, 400, Bitmap.Config.ARGB_8888).apply { eraseColor(color) }
        val layout = PuzzleLayout.forImage(picture.width, picture.height, targetPieces = 24)
        val cut = PuzzleCut(layout, seed = 1)
        val board = BoardSize.forPicture(layout, screenAspectRatio = 0.5f)
        val allPieces = PieceGroup((0 until layout.grid.pieceCount).toSet(), Point(100f, 500f))
        GameUiState.Playing(
            if (isComplete) PuzzleState(layout, board, listOf(allPieces)) else shuffledPuzzle(layout, board, seed = 1),
            cut,
            PieceImages.cut(picture, cut)
        )
    }
}
