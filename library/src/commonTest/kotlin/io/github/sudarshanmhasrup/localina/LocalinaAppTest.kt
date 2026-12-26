package io.github.sudarshanmhasrup.localina

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import io.github.sudarshanmhasrup.localina.api.LocaleUpdater
import io.github.sudarshanmhasrup.localina.api.LocalinaApp
import io.github.sudarshanmhasrup.localina.internal.LocaleStorage
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

@OptIn(ExperimentalTestApi::class)
class LocalinaAppTest {
    private val storage = FakeStorage()

    @BeforeTest
    fun prepare() {
        installLanguageOverride()
        LocaleUpdater.resetForTest()
    }

    @AfterTest
    fun reset() = LocaleUpdater.resetForTest()

    @Test
    fun changesTheLanguageEverywhere() = runLocalinaTest {
        setContent { LocalinaApp(storage) { TestScreen() } }

        for (tag in listOf("hi", "pt-BR", "mr")) {
            switchTo(tag)
            onNodeWithTag("language").assertTextEquals(tag)
            onNodeWithTag("item 0").assertTextEquals(tag)
            onNodeWithTag("popup").assertTextEquals(tag)
        }
    }

    @Test
    fun keepsTheStateWhenTheLanguageChanges() = runLocalinaTest {
        lateinit var list: LazyListState
        setContent { LocalinaApp(storage) { TestScreen(onList = { list = it }) } }

        onNodeWithTag("input").performTextInput("typed")
        runOnIdle { list.requestScrollToItem(20) }
        switchTo("hi")

        onNodeWithTag("input").assertTextEquals("typed")
        onNodeWithTag("item 20").assertTextEquals("hi")
        runOnIdle { assertEquals(20, list.firstVisibleItemIndex) }
    }

    @Test
    fun goesBackToTheSystemLanguage() = runLocalinaTest {
        setContent { LocalinaApp(storage) { TestScreen() } }
        waitForIdle()
        val systemLanguage = Locale.current.toLanguageTag()

        switchTo("hi")
        LocaleUpdater.resetLocale()
        waitForIdle()

        onNodeWithTag("language").assertTextEquals(systemLanguage)
    }

    @Test
    fun layoutDirectionFollowsTheLanguage() = runLocalinaTest {
        setContent { LocalinaApp(storage) { TestScreen() } }

        onNodeWithTag("direction").assertTextEquals("Ltr")
        switchTo("ar")
        onNodeWithTag("direction").assertTextEquals("Rtl")
        switchTo("hi")
        onNodeWithTag("direction").assertTextEquals("Ltr")
    }

    @Test
    fun startsInTheSavedLanguage() = runLocalinaTest {
        storage.saved = "mr"
        setContent { LocalinaApp(storage) { TestScreen() } }

        onNodeWithTag("language").assertTextEquals("mr")
    }

    @Test
    fun savesAndForgetsTheLanguage() = runLocalinaTest {
        setContent { LocalinaApp(storage) { TestScreen() } }

        switchTo("hi")
        assertEquals("hi", storage.saved)

        LocaleUpdater.resetLocale()
        waitForIdle()
        assertNull(storage.saved)
    }

    @Test
    fun rememberLocaleSavesOnTheDevice() = runLocalinaTest {
        var isShown by mutableStateOf(true)
        var rememberLocale by mutableStateOf(true)
        setContent { if (isShown) LocalinaApp(rememberLocale) { TestScreen() } }
        switchTo("hi")

        // A new run of the app: nothing in memory, only what is on the device.
        fun restart() {
            isShown = false
            waitForIdle()
            LocaleUpdater.resetForTest()
            isShown = true
            waitForIdle()
        }

        restart()
        onNodeWithTag("language").assertTextEquals("hi")

        rememberLocale = false
        restart()
        assertNull(LocaleUpdater.currentLocale)

        rememberLocale = true
        LocaleUpdater.resetLocale()
        waitForIdle()
        restart()
        assertNull(LocaleUpdater.currentLocale)
    }

    private fun ComposeUiTest.switchTo(tag: String) {
        LocaleUpdater.updateLocale(tag)
        waitForIdle()
    }
}

/** Shows the platform language directly, in a lazy list and in a popup. */
@Composable
private fun TestScreen(onList: (LazyListState) -> Unit = {}) {
    var input by remember { mutableStateOf("") }
    val list = rememberLazyListState().also(onList)
    Column {
        LanguageText("language")
        BasicText(LocalLayoutDirection.current.name, Modifier.testTag("direction"))
        BasicTextField(input, { input = it }, Modifier.testTag("input"))
        LazyColumn(Modifier.height(100.dp), list) {
            items(100) { LanguageText("item $it") }
        }
        Popup { LanguageText("popup") }
    }
}

/** Has no parameter that changes, so it only updates when Localina makes it. */
@Composable
private fun LanguageText(tag: String) =
    BasicText(Locale.current.toLanguageTag(), Modifier.testTag(tag))

private class FakeStorage : LocaleStorage {
    var saved: String? = null

    override fun read(): String? = saved

    override fun write(locale: String?) {
        saved = locale
    }
}