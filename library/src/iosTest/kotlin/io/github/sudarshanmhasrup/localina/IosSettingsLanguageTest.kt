package io.github.sudarshanmhasrup.localina

import androidx.compose.ui.test.ExperimentalTestApi
import io.github.sudarshanmhasrup.localina.api.LocaleUpdater
import io.github.sudarshanmhasrup.localina.api.LocalinaApp
import platform.Foundation.NSUserDefaults
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

/** iOS keeps the language picked for the app in its Settings under the key Localina also uses. */
@OptIn(ExperimentalTestApi::class)
class IosSettingsLanguageTest {
    private val defaults = NSUserDefaults.standardUserDefaults

    @BeforeTest
    @AfterTest
    fun reset() {
        LocaleUpdater.resetForTest()
        defaults.removeObjectForKey("AppleLanguages")
        defaults.removeObjectForKey("io.github.sudarshanmhasrup.localina.override")
    }

    @Test
    fun keepsTheLanguagePickedInSettings() = runLocalinaTest {
        defaults.setObject(listOf("fr"), "AppleLanguages")
        setContent { LocalinaApp(rememberLocale = false) {} }
        waitForIdle()

        assertEquals<List<*>?>(listOf("fr"), defaults.arrayForKey("AppleLanguages"))
    }
}