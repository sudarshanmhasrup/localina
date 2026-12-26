package io.github.sudarshanmhasrup.localina.internal

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue

/**
 * Sets the language of the platform and provides it to the UI.
 *
 * Compose reads the platform language without observing it, so a change alone would not update the
 * UI. Every actual provides the language through a static composition local: when its value
 * changes, Compose recomposes the whole content and keeps its state.
 */
@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal expect object LocalAppLocale {
    /**
     * @param value The language tag to use, or `null` for the system language.
     */
    @Composable
    fun provides(value: String?): Array<ProvidedValue<*>>
}