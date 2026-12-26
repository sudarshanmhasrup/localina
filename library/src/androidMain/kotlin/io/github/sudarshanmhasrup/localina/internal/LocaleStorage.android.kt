package io.github.sudarshanmhasrup.localina.internal

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@Composable
internal actual fun rememberLocaleStorage(): LocaleStorage {
    val context = LocalContext.current.applicationContext ?: LocalContext.current
    return remember(context) { AndroidLocaleStorage(context) }
}

private class AndroidLocaleStorage(context: Context) : LocaleStorage {
    private val preferences =
        context.getSharedPreferences(LOCALE_STORAGE_NAME, Context.MODE_PRIVATE)

    override fun read(): String? = preferences.getString(LOCALE_STORAGE_KEY, null)

    override fun write(locale: String?) {
        // Android removes the key when the value is null.
        preferences.edit().putString(LOCALE_STORAGE_KEY, locale).apply()
    }
}