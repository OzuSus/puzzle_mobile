package ozu.puzzle

import android.app.LocaleConfig
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.view.View
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.SdkSuppress
import androidx.test.platform.app.InstrumentationRegistry
import java.util.Locale
import org.junit.Assert.assertEquals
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
    fun everySupportedLanguageIsTranslated() {
        val english = context.forLanguage("en").getString(HomeR.string.home_coming_soon)
        val missing =
            TRANSLATED_LANGUAGES.filter {
                context.forLanguage(it).getString(HomeR.string.home_coming_soon) == english
            }

        assertEquals(emptyList<String>(), missing)
    }

    @Test
    fun unsupportedLanguageFallsBackToEnglish() {
        val english = context.forLanguage("en").getString(HomeR.string.home_coming_soon)

        assertEquals(english, context.forLanguage("sw").getString(HomeR.string.home_coming_soon))
    }

    @Test
    fun rightToLeftLanguagesMirrorTheLayout() {
        listOf("ar", "fa", "he", "ur").forEach {
            val direction = context.forLanguage(it).resources.configuration.layoutDirection
            assertEquals(it, View.LAYOUT_DIRECTION_RTL, direction)
        }
    }

    @Test
    @SdkSuppress(minSdkVersion = Build.VERSION_CODES.TIRAMISU)
    fun systemSettingsOfferEverySupportedLanguage() {
        val locales = checkNotNull(LocaleConfig(context).supportedLocales)
        val offered = (0 until locales.size()).map { locales.get(it) }
        val missing =
            (TRANSLATED_LANGUAGES + "en").map(Locale::forLanguageTag).filterNot { it in offered }

        assertEquals(emptyList<Locale>(), missing)
    }

    private fun Context.forLanguage(tag: String): Context {
        val configuration = Configuration(resources.configuration)
        configuration.setLocale(Locale.forLanguageTag(tag))
        return createConfigurationContext(configuration)
    }

    private companion object {
        /** Every language in docs/I18N.md except English, which is the source. */
        val TRANSLATED_LANGUAGES =
            listOf(
                "ar", "bg", "bn", "ca", "cs", "da", "de", "el", "es", "et", "fa", "fi", "fil", "fr", "hi",
                "hr", "hu", "id", "it", "he", "ja", "ko", "lt", "lv", "ms", "nb", "nl", "pl", "pt-BR",
                "pt-PT", "ro", "ru", "sk", "sl", "sr", "sv", "th", "tr", "uk", "ur", "vi", "zh-CN", "zh-TW"
            )
    }
}
