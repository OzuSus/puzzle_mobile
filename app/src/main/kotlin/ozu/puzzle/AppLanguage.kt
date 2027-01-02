package ozu.puzzle

import android.app.LocaleManager
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import java.util.Locale

/** Used until the player picks a language, whatever the device language is. */
private val defaultLanguage = Locale.ENGLISH

/**
 * Returns a context that reads resources in the default language, or this context unchanged when the player has
 * picked a language, because Android has already applied that choice to it.
 *
 * Nothing is stored here, so a later launch can never overwrite the choice of the player.
 */
internal fun Context.withAppLanguage(languageChosen: Boolean = hasChosenLanguage()): Context {
    if (languageChosen) return this

    // Only the language may be overridden. A full copy would also freeze the theme, font size and orientation.
    val override = Configuration()
    override.fontScale = 0f
    override.setLocale(defaultLanguage)
    return createConfigurationContext(override)
}

/** Android 13 added a language setting per app. Older versions get a choice with the in-app picker. */
private fun Context.hasChosenLanguage(): Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
    !getSystemService(LocaleManager::class.java).applicationLocales.isEmpty
