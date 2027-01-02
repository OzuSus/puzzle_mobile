package ozu.puzzle

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import ozu.puzzle.feature.game.GameScreen
import ozu.puzzle.feature.game.GameViewModel
import ozu.puzzle.feature.home.HomeScreen

private enum class Screen { Home, Game }

/** See docs/UI.md, Motion. */
private const val SCREEN_CHANGE_MILLIS = 250

/** Moves between screens. Features do not know each other and only report what the player wants. */
@Composable
internal fun PuzzleApp(gameViewModel: GameViewModel) {
    var screen by rememberSaveable { mutableStateOf(Screen.Home) }
    BackHandler(enabled = screen != Screen.Home) { screen = Screen.Home }

    Crossfade(screen, animationSpec = tween(SCREEN_CHANGE_MILLIS), label = "screen") { current ->
        when (current) {
            Screen.Home ->
                HomeScreen(
                    onPlay = {
                        gameViewModel.onPlay()
                        screen = Screen.Game
                    }
                )

            Screen.Game ->
                GameScreen(
                    uiState = gameViewModel.uiState,
                    onStart = gameViewModel::start,
                    onRelease = gameViewModel::release,
                    onBack = { screen = Screen.Home }
                )
        }
    }
}
