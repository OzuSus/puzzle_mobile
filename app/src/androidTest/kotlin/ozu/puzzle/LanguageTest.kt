package ozu.puzzle

import android.app.LocaleConfig
import android.app.LocaleManager
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import android.view.View
import androidx.test.core.app.ActivityScenario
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
    fun appIsInEnglishOnDevicesInAnotherLanguage() {
        val english = context.forLanguage("en").getString(HomeR.string.home_coming_soon)

        listOf("vi", "fr", "ar").forEach {
            val appContext = context.forLanguage(it).withAppLanguage(languageChosen = false)

            assertEquals(it, english, appContext.getString(HomeR.string.home_coming_soon))
            assertEquals(it, View.LAYOUT_DIRECTION_LTR, appContext.resources.configuration.layoutDirection)
        }
    }

    @Test
    fun defaultLanguageKeepsTheFontSizeAndThemeOfTheDevice() {
        val device = Configuration(context.resources.configuration)
        device.fontScale = 2f
        device.uiMode = Configuration.UI_MODE_TYPE_NORMAL or Configuration.UI_MODE_NIGHT_YES

        val app =
            context
                .createConfigurationContext(device)
                .withAppLanguage(languageChosen = false)
                .resources
                .configuration

        assertEquals(2f, app.fontScale)
        assertEquals(Configuration.UI_MODE_NIGHT_YES, app.uiMode and Configuration.UI_MODE_NIGHT_MASK)
    }

    @Test
    fun chosenLanguageIsNotReplacedByTheDefault() {
        val vietnamese = context.forLanguage("vi")

        val appContext = vietnamese.withAppLanguage(languageChosen = true)

        assertEquals("Xếp hình", appContext.getString(HomeR.string.home_title))
    }

    @Test
    @SdkSuppress(minSdkVersion = Build.VERSION_CODES.TIRAMISU)
    fun languageFromSystemSettingsSurvivesEveryLaunch() {
        val localeManager = context.getSystemService(LocaleManager::class.java)
        localeManager.applicationLocales = LocaleList.forLanguageTags("vi")
        try {
            repeat(2) {
                ActivityScenario.launch(MainActivity::class.java).use { scenario ->
                    scenario.onActivity { assertEquals("Xếp hình", it.getString(HomeR.string.home_title)) }
                }
            }
            assertEquals("vi", localeManager.applicationLocales.toLanguageTags())
        } finally {
            localeManager.applicationLocales = LocaleList.getEmptyLocaleList()
        }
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
