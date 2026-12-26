package io.github.sudarshanmhasrup.localina.api

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import io.github.sudarshanmhasrup.localina.internal.normalizeLanguageTag

/**
 * Reads and changes the language of your Compose Multiplatform app in real time.
 *
 * Your UI must be inside [LocalinaApp] for the change to show.
 *
 * Example usage:
 * ```
 * LocaleUpdater.updateLocale(locale = "hi")
 * LocaleUpdater.currentLocale // "hi"
 * LocaleUpdater.resetLocale()
 * ```
 */
public object LocaleUpdater {
    private var isLocaleChosen = false

    /**
     * The language the app is set to, as a language tag such as `"hi"` or `"pt-BR"`, or `null`
     * while the app follows the system language.
     *
     * Composables that read this value recompose when it changes. A remembered language is
     * available here once [LocalinaApp] is in the composition.
     */
    public var currentLocale: String? by mutableStateOf(null)
        private set

    /**
     * Changes the language of the app.
     *
     * @param locale The language tag to switch to, for example `"en"`, `"hi"` or `"pt-BR"`. An
     * underscore works too (`"pt_BR"`).
     * @throws IllegalArgumentException If [locale] is not a valid language tag.
     */
    public fun updateLocale(locale: String) {
        currentLocale = normalizeLanguageTag(locale)
        isLocaleChosen = true
    }

    /**
     * Goes back to the system language and forgets the remembered one.
     */
    public fun resetLocale() {
        currentLocale = null
        isLocaleChosen = true
    }

    /**
     * Applies the language saved in an earlier run, unless the app already chose one in this run.
     */
    internal fun restoreLocale(savedLocale: String?) {
        if (isLocaleChosen || savedLocale == null) return
        currentLocale = runCatching { normalizeLanguageTag(savedLocale) }.getOrNull()
    }

    /**
     * Puts the object back to how it is when the app starts, so tests do not affect each other.
     */
    internal fun resetForTest() {
        currentLocale = null
        isLocaleChosen = false
    }
}