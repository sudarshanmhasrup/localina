package io.github.sudarshanmhasrup.localina.api

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import io.github.sudarshanmhasrup.localina.internal.LocalAppLocale
import io.github.sudarshanmhasrup.localina.internal.LocaleStorage
import io.github.sudarshanmhasrup.localina.internal.isRightToLeft
import io.github.sudarshanmhasrup.localina.internal.rememberLocaleStorage

/**
 * The root composable of the Localina library.
 *
 * Wrap your app's UI in it to change the language in real time with [LocaleUpdater.updateLocale].
 * The UI recomposes in the new language and keeps its state, such as typed text and scroll
 * positions. The layout direction follows the chosen language.
 *
 * A value you compute from the language inside `remember` needs [LocaleUpdater.currentLocale] as a
 * key, otherwise it keeps the old language.
 *
 * Example:
 * ```
 * @Composable
 * fun App() {
 *     LocalinaApp {
 *         // Your app UI here
 *     }
 * }
 * ```
 *
 * @param rememberLocale Whether to save the chosen language on the device and use it again the next
 * time the app starts. Pass `false` if your app saves the language itself.
 * @param content The composable content of your app.
 */
@Composable
public fun LocalinaApp(rememberLocale: Boolean = true, content: @Composable () -> Unit) {
    LocalinaApp(storage = if (rememberLocale) rememberLocaleStorage() else null, content = content)
}

@Composable
internal fun LocalinaApp(storage: LocaleStorage?, content: @Composable () -> Unit) {
    remember(storage) { storage?.also { LocaleUpdater.restoreLocale(it.read()) } }

    val currentLocale = LocaleUpdater.currentLocale
    LaunchedEffect(storage, currentLocale) { storage?.write(currentLocale) }

    val layoutDirection = when {
        currentLocale == null -> LocalLayoutDirection.current
        isRightToLeft(currentLocale) -> LayoutDirection.Rtl
        else -> LayoutDirection.Ltr
    }
    CompositionLocalProvider(
        *LocalAppLocale.provides(currentLocale),
        LocalLayoutDirection provides layoutDirection,
        content = content
    )
}