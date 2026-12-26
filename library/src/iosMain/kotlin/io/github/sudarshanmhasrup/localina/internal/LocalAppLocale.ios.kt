package io.github.sudarshanmhasrup.localina.internal

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.staticCompositionLocalOf
import platform.Foundation.NSUserDefaults

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal actual object LocalAppLocale {
    private const val LANGUAGES_KEY = "AppleLanguages"

    /**
     * Marks that Localina, not the iOS Settings app, wrote [LANGUAGES_KEY]. It is saved because the
     * languages stay on the device after the app closes.
     */
    private const val OVERRIDE_KEY = "$LOCALE_STORAGE_NAME.override"

    private val localAppLocale = staticCompositionLocalOf<String?> { null }

    @Composable
    actual fun provides(value: String?): Array<ProvidedValue<*>> {
        val defaults = NSUserDefaults.standardUserDefaults
        if (value != null) {
            defaults.setObject(listOf(value), LANGUAGES_KEY)
            defaults.setBool(true, OVERRIDE_KEY)
        } else if (defaults.boolForKey(OVERRIDE_KEY)) {
            defaults.removeObjectForKey(LANGUAGES_KEY)
            defaults.removeObjectForKey(OVERRIDE_KEY)
        }
        return arrayOf(localAppLocale provides value)
    }
}