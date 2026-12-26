@file:OptIn(ExperimentalWasmJsInterop::class)

package io.github.sudarshanmhasrup.localina.internal

import androidx.compose.runtime.Composable
import kotlin.js.ExperimentalWasmJsInterop
import kotlin.js.js

@Composable
internal actual fun rememberLocaleStorage(): LocaleStorage = WebLocaleStorage

private object WebLocaleStorage : LocaleStorage {
    private const val KEY = "$LOCALE_STORAGE_NAME.$LOCALE_STORAGE_KEY"

    override fun read(): String? = readLocalStorage(KEY)

    override fun write(locale: String?) {
        if (locale == null) removeFromLocalStorage(KEY) else writeLocalStorage(KEY, locale)
    }
}

// A browser throws when the user blocks site data. The app then works without a saved language.
private fun readLocalStorage(key: String): String? =
    js("{ try { return window.localStorage.getItem(key); } catch (e) { return null; } }")

private fun writeLocalStorage(key: String, value: String): Unit =
    js("{ try { window.localStorage.setItem(key, value); } catch (e) {} }")

private fun removeFromLocalStorage(key: String): Unit =
    js("{ try { window.localStorage.removeItem(key); } catch (e) {} }")