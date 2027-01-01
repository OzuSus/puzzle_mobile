package ozu.puzzle

import android.app.LocaleConfig
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.SdkSuppress
import androidx.test.platform.app.InstrumentationRegistry
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import ozu.puzzle.feature.home.R as HomeR

@RunWith(AndroidJUnit4::class)
class LanguageTest {
    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun vietnameseIsTranslated() {
        assertEquals("Xếp hình", context.forLanguage("vi").getString(HomeR.string.home_title))
    }

    @Test
    fun unsupportedLanguageFallsBackToEnglish() {
        assertEquals("Puzzle", context.forLanguage("sw").getString(HomeR.string.home_title))
    }

    @Test
    @SdkSuppress(minSdkVersion = Build.VERSION_CODES.TIRAMISU)
    fun systemSettingsOfferEverySupportedLanguage() {
        val locales = LocaleConfig(context).supportedLocales
        val languages = (0 until (locales?.size() ?: 0)).map { locales!!.get(it).language }

        assertTrue("Found $languages", languages.containsAll(listOf("en", "vi")))
    }

    private fun Context.forLanguage(tag: String): Context {
        val configuration = Configuration(resources.configuration)
        configuration.setLocale(Locale.forLanguageTag(tag))
        return createConfigurationContext(configuration)
    }
}
