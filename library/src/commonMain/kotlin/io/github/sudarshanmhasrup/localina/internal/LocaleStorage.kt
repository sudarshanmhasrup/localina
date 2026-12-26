package io.github.sudarshanmhasrup.localina.internal

import androidx.compose.runtime.Composable

/**
 * Keeps the chosen language on the device between runs of the app.
 */
internal interface LocaleStorage {
    fun read(): String?

    /**
     * Saves [locale], or deletes the saved language when it is `null`.
     */
    fun write(locale: String?)
}

internal const val LOCALE_STORAGE_NAME = "io.github.sudarshanmhasrup.localina"
internal const val LOCALE_STORAGE_KEY = "locale"

@Composable
internal expect fun rememberLocaleStorage(): LocaleStorage