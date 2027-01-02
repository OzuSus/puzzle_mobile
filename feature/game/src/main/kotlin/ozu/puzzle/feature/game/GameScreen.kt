package ozu.puzzle.feature.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import java.math.RoundingMode
import java.text.NumberFormat
import ozu.puzzle.core.designsystem.PuzzleSpacing
import ozu.puzzle.core.designsystem.PuzzleTheme
import ozu.puzzle.core.designsystem.R as DesignR

/**
 * @param onStart called with the width / height of the board area once it is known, and again to retry after an error
 */
@Composable
fun GameScreen(
    uiState: GameUiState,
    onStart: (screenAspectRatio: Float) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(Modifier.safeDrawingPadding()) {
            GameTopBar(progress = (uiState as? GameUiState.Playing)?.puzzle?.progress, onBack = onBack)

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

                    is GameUiState.Playing -> {
                        val title = stringResource(PuzzlePicture.MountainLake.title)
                        PuzzleBoard(
                            puzzle = uiState.puzzle,
                            pieces = uiState.pieces,
                            modifier = Modifier.fillMaxSize().semantics { contentDescription = title }
                        )
                    }
                }
            }
        }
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
    PuzzleTheme { GameScreen(GameUiState.Loading, onStart = {}, onBack = {}) }
}

@Preview
@Composable
private fun GameScreenErrorPreview() {
    PuzzleTheme { GameScreen(GameUiState.Error, onStart = {}, onBack = {}) }
}
