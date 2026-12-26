package io.github.sudarshanmhasrup.localina.internal

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.staticCompositionLocalOf
import java.util.Locale

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal actual object LocalAppLocale {
    private val localAppLocale = staticCompositionLocalOf<String?> { null }
    private var systemLocale: Locale? = null

    @Composable
    actual fun provides(value: String?): Array<ProvidedValue<*>> {
        if (value != null) {
            if (systemLocale == null) systemLocale = Locale.getDefault()
            Locale.setDefault(Locale.forLanguageTag(value))
        } else {
            systemLocale?.let { Locale.setDefault(it) }
            systemLocale = null
        }
        return arrayOf(localAppLocale provides value)
    }
}