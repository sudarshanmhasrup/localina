package io.github.sudarshanmhasrup.localina

import io.github.sudarshanmhasrup.localina.internal.JvmLocaleStorage
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class JvmLocaleStorageTest {
    private val first = JvmLocaleStorage("localina test app 1")
    private val second = JvmLocaleStorage("localina test app 2")

    @AfterTest
    fun clean() = listOf(first, second).forEach { it.write(null) }

    @Test
    fun keepsTheLanguageOfEachAppApart() {
        first.write("hi")
        assertEquals("hi", JvmLocaleStorage("localina test app 1").read())
        assertNull(second.read())

        first.write(null)
        assertNull(first.read())
    }
}