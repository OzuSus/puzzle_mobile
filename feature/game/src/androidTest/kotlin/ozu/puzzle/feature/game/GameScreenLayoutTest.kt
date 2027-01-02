package ozu.puzzle.feature.game

import android.app.Application
import android.content.Context
import android.content.res.Configuration
import android.graphics.Bitmap
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.DeviceConfigurationOverride
import androidx.compose.ui.test.FontScale
import androidx.compose.ui.test.ForcedSize
import androidx.compose.ui.test.LayoutDirection
import androidx.compose.ui.test.Locales
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.then
import androidx.compose.ui.text.intl.LocaleList
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.test.filters.SdkSuppress
import androidx.test.platform.app.InstrumentationRegistry
import java.util.Locale
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import ozu.puzzle.core.designsystem.PuzzleTheme

@Composable
private fun Game(viewModel: GameViewModel) = PuzzleTheme {
    GameScreen(viewModel.uiState, onStart = viewModel::start, onRelease = viewModel::release, onBack = {})
}

private fun Context.forLanguage(tag: String): Context {
    val configuration = Configuration(resources.configuration)
    configuration.setLocale(Locale.forLanguageTag(tag))
    return createConfigurationContext(configuration)
}

/** Puts every piece exactly to its first neighbour. */
private fun GameViewModel.complete() {
    for (piece in 1 until (uiState as GameUiState.Playing).puzzle.layout.grid.pieceCount) {
        val puzzle = (uiState as GameUiState.Playing).puzzle
        val neighbour = puzzle.layout.grid.neighboursOf(piece).first()
        val distance = puzzle.groupOf(neighbour).offset - puzzle.groupOf(piece).offset
        release(PieceRelease(piece, distance.x, distance.y, maxSnapDistance = 1f))
    }
}

/** Screens and languages that need more room or another direction, see the checklist in docs/UI.md. */
class GameScreenLayoutTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun smallScreenWithLargeFontShowsEverything() =
        checkLayout(DpSize(320.dp, 560.dp), language = "de", minBoardHeight = 300)

    @Test
    fun landscapeWithLargeFontShowsEverything() =
        checkLayout(DpSize(640.dp, 320.dp), language = "fil", minBoardHeight = 160)

    @Test
    @SdkSuppress(minSdkVersion = Build.VERSION_CODES.O)
    fun boardIsNotMirroredInRightToLeftLanguages() {
        val viewModel = startGame()
        var direction by mutableStateOf(LayoutDirection.Ltr)
        composeRule.setContent {
            DeviceConfigurationOverride(DeviceConfigurationOverride.LayoutDirection(direction)) { Game(viewModel) }
        }
        val leftToRight = captureBoard()

        direction = LayoutDirection.Rtl

        assertTrue(leftToRight.sameAs(captureBoard()))
    }

    private fun checkLayout(size: DpSize, language: String, minBoardHeight: Int) {
        val viewModel = startGame()
        composeRule.setContent {
            DeviceConfigurationOverride(
                DeviceConfigurationOverride.ForcedSize(size) then
                    DeviceConfigurationOverride.FontScale(2f) then
                    DeviceConfigurationOverride.Locales(LocaleList(language))
            ) { Game(viewModel) }
        }
        val translated = context.forLanguage(language)

        composeRule.onNodeWithContentDescription(translated.getString(R.string.game_back)).assertIsDisplayed()
        composeRule.onNodeWithText(translated.getString(R.string.game_fit_board)).assertIsDisplayed()
        composeRule
            .onNodeWithContentDescription(translated.getString(R.string.game_picture_mountain_lake))
            .assertHeightIsAtLeast(minBoardHeight.dp)

        composeRule.runOnUiThread { viewModel.complete() }
        composeRule.onNodeWithText(translated.getString(R.string.game_completed)).assertIsDisplayed()
    }

    private fun captureBoard(): Bitmap {
        composeRule.waitForIdle()
        return composeRule
            .onNodeWithContentDescription(context.getString(R.string.game_picture_mountain_lake))
            .captureToImage()
            .asAndroidBitmap()
    }

    private fun startGame(): GameViewModel {
        val viewModel = GameViewModel(context.applicationContext as Application)
        composeRule.runOnUiThread { viewModel.start(screenAspectRatio = 0.5f, seed = 1) }
        composeRule.waitUntil(30_000) { viewModel.uiState is GameUiState.Playing }
        return viewModel
    }
}
