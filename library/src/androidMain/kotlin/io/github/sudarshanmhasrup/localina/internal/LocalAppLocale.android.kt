package io.github.sudarshanmhasrup.localina.internal

import android.content.res.Configuration
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalConfiguration
import java.util.Locale

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal actual object LocalAppLocale {
    private val localAppLocale = staticCompositionLocalOf<String?> { null }
    private var system: SystemLocale? = null

    @Composable
    actual fun provides(value: String?): Array<ProvidedValue<*>> {
        val systemConfiguration = LocalConfiguration.current
        if (value == null) {
            restoreSystemLocale(systemConfiguration)
            return arrayOf(
                LocalConfiguration provides systemConfiguration,
                localAppLocale provides null
            )
        }

        if (system == null) {
            system = SystemLocale(systemConfiguration.primaryLocale, Locale.getDefault())
        }
        val locale = Locale.forLanguageTag(value)
        Locale.setDefault(locale)

        val configuration = Configuration(systemConfiguration).apply { setLocale(locale) }
        return arrayOf(LocalConfiguration provides configuration, localAppLocale provides value)
    }

    private fun restoreSystemLocale(configuration: Configuration) {
        val saved = system ?: return
        // The user may have changed the system language while the app used its own.
        val current = configuration.primaryLocale
        Locale.setDefault(if (current == saved.configured) saved.default else current)
        system = null
    }

    private class SystemLocale(val configured: Locale, val default: Locale)
}

private val Configuration.primaryLocale: Locale
    get() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
        locales[0]
    } else {
        @Suppress("DEPRECATION")
        locale
    }