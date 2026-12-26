package io.github.sudarshanmhasrup.localina.internal

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.staticCompositionLocalOf
import io.github.sudarshanmhasrup.localina.external.window

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal actual object LocalAppLocale {
    private val localAppLocale = staticCompositionLocalOf<String?> { null }

    @Composable
    actual fun provides(value: String?): Array<ProvidedValue<*>> {
        window.__customLocale = value
        return arrayOf(localAppLocale provides value)
    }
}