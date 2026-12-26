package io.github.sudarshanmhasrup.localina

import io.github.sudarshanmhasrup.localina.internal.isRightToLeft
import io.github.sudarshanmhasrup.localina.internal.normalizeLanguageTag
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LanguageTagTest {
    @Test
    fun writesTagsTheStandardWay() {
        val expected = mapOf(
            "hi" to "hi",
            "EN" to "en",
            "pt_BR" to "pt-BR",
            "pt-br" to "pt-BR",
            " mr " to "mr",
            "ZH_hant_tw" to "zh-Hant-TW",
            "es-419" to "es-419",
            "sl-ROZAJ" to "sl-rozaj",
            "de-1996" to "de-1996",
            "ar-EG-u-NU-latn" to "ar-EG-u-nu-latn"
        )
        expected.forEach { (tag, result) -> assertEquals(result, normalizeLanguageTag(tag)) }
    }

    @Test
    fun rejectsInvalidTags() {
        val invalid = listOf("", " ", "e", "not a tag", "pt-rBR", "en-", "-en", "en--US", "12")
        invalid.forEach { tag ->
            assertFailsWith<IllegalArgumentException>(tag) { normalizeLanguageTag(tag) }
        }
    }

    @Test
    fun knowsTheWritingDirection() {
        val rightToLeft = listOf("ar", "ar-EG", "he", "fa", "ur-PK", "az-Arab")
        rightToLeft.forEach { assertTrue(isRightToLeft(it), it) }

        val leftToRight = listOf("en", "hi", "pt-BR", "ks-Deva", "az", "zh-Hant")
        leftToRight.forEach { assertFalse(isRightToLeft(it), it) }
    }
}