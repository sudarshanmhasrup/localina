package io.github.sudarshanmhasrup.localina.internal

import androidx.compose.runtime.Composable
import platform.Foundation.NSUserDefaults

@Composable
internal actual fun rememberLocaleStorage(): LocaleStorage = IosLocaleStorage

private object IosLocaleStorage : LocaleStorage {
    private const val KEY = "$LOCALE_STORAGE_NAME.$LOCALE_STORAGE_KEY"

    override fun read(): String? = NSUserDefaults.standardUserDefaults.stringForKey(KEY)

    override fun write(locale: String?) {
        if (locale == null) {
            NSUserDefaults.standardUserDefaults.removeObjectForKey(KEY)
        } else {
            NSUserDefaults.standardUserDefaults.setObject(locale, KEY)
        }
    }
}