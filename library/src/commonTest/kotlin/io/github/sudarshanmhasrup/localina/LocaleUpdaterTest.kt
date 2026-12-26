package io.github.sudarshanmhasrup.localina

import io.github.sudarshanmhasrup.localina.api.LocaleUpdater
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

class LocaleUpdaterTest {
    @BeforeTest
    @AfterTest
    fun reset() = LocaleUpdater.resetForTest()

    @Test
    fun followsTheSystemAtFirst() = assertNull(LocaleUpdater.currentLocale)

    @Test
    fun updatesAndResetsTheLocale() {
        LocaleUpdater.updateLocale("pt_BR")
        assertEquals("pt-BR", LocaleUpdater.currentLocale)

        LocaleUpdater.resetLocale()
        assertNull(LocaleUpdater.currentLocale)
    }

    @Test
    fun keepsTheLocaleWhenTheNewOneIsInvalid() {
        LocaleUpdater.updateLocale("hi")
        assertFailsWith<IllegalArgumentException> { LocaleUpdater.updateLocale("not a tag") }
        assertEquals("hi", LocaleUpdater.currentLocale)
    }

    @Test
    fun restoresTheSavedLocale() {
        LocaleUpdater.restoreLocale("mr")
        assertEquals("mr", LocaleUpdater.currentLocale)
    }

    @Test
    fun choiceOfTheAppWinsOverTheSavedLocale() {
        LocaleUpdater.updateLocale("hi")
        LocaleUpdater.restoreLocale("mr")
        assertEquals("hi", LocaleUpdater.currentLocale)

        LocaleUpdater.resetLocale()
        LocaleUpdater.restoreLocale("mr")
        assertNull(LocaleUpdater.currentLocale)
    }

    @Test
    fun ignoresADamagedSavedLocale() {
        LocaleUpdater.restoreLocale("not a tag")
        assertNull(LocaleUpdater.currentLocale)
    }
}