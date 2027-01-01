package ozu.puzzle

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class MainActivityTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun appOpensOnHomeScreen() {
        val title = composeRule.activity.getString(ozu.puzzle.feature.home.R.string.home_title)

        composeRule.onNodeWithText(title).assertIsDisplayed()
    }
}
