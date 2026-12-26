package io.github.sudarshanmhasrup.localina.internal

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import java.util.UUID
import java.util.prefs.Preferences

@Composable
internal actual fun rememberLocaleStorage(): LocaleStorage = remember { JvmLocaleStorage(appId()) }

/**
 * Java preferences are shared by every Java app of the user, so each app gets its own node.
 */
internal class JvmLocaleStorage(private val appId: String) : LocaleStorage {
    override fun read(): String? = runCatching { node().get(LOCALE_STORAGE_KEY, null) }.getOrNull()

    override fun write(locale: String?) {
        // Saving is best effort: a locked-down machine must not crash the app.
        runCatching {
            val node = node()
            if (locale == null) {
                node.remove(LOCALE_STORAGE_KEY)
            } else {
                node.put(LOCALE_STORAGE_KEY, locale)
            }
            node.flush()
        }
    }

    // A node name has a length limit, so the id is shortened to a UUID.
    private fun node(): Preferences = Preferences.userRoot()
        .node(LOCALE_STORAGE_NAME.replace('.', '/'))
        .node(UUID.nameUUIDFromBytes(appId.encodeToByteArray()).toString())
}

/**
 * The path of a packaged app, and the main class it runs.
 */
private fun appId(): String {
    val appPath = System.getProperty("jpackage.app-path").orEmpty()
    val mainClass = System.getProperty("sun.java.command").orEmpty().substringBefore(' ')
    return "$appPath|$mainClass"
}