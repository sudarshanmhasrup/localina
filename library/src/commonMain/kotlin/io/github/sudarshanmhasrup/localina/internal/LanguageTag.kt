package io.github.sudarshanmhasrup.localina.internal

// The anchors are needed: in JavaScript, matches() does not try every way to match the whole text.
private val languageTagPattern = Regex(
    "^([a-zA-Z]{2,3}|[a-zA-Z]{5,8})" + // Language
        "(-[a-zA-Z]{4})?" + // Script
        "(-([a-zA-Z]{2}|[0-9]{3}))?" + // Region
        "(-([a-zA-Z0-9]{5,8}|[0-9][a-zA-Z0-9]{3}))*" + // Variants
        "(-[a-zA-Z0-9](-[a-zA-Z0-9]{2,8})+)*$" // Extensions, such as the numbering system
)

private val rightToLeftLanguages =
    setOf("ar", "ckb", "dv", "fa", "he", "iw", "ji", "ks", "ps", "sd", "ug", "ur", "yi")

private val rightToLeftScripts = setOf("Adlm", "Arab", "Hebr", "Nkoo", "Rohg", "Syrc", "Thaa")

/**
 * Checks a language tag and writes it the standard way, for example `pt_br` becomes `pt-BR`.
 */
internal fun normalizeLanguageTag(tag: String): String {
    val hyphenated = tag.trim().replace('_', '-')
    require(languageTagPattern.matches(hyphenated)) {
        "\"$tag\" is not a valid language tag. Use a tag such as \"hi\" or \"pt-BR\"."
    }

    val parts = hyphenated.split('-')
    val extensionStart = parts.indexOfFirst { it.length == 1 }.takeIf { it != -1 } ?: parts.size
    return parts.mapIndexed { index, part ->
        when {
            index == 0 || index >= extensionStart -> part.lowercase()
            part.length == 2 -> part.uppercase()
            part.length == 4 && part.first().isLetter() ->
                part.lowercase().replaceFirstChar { it.uppercase() }
            else -> part.lowercase()
        }
    }.joinToString("-")
}

/**
 * Whether the language of a normalized tag is written from right to left. A script in the tag
 * decides over the language: `az-Arab` is right-to-left, `ks-Deva` is not.
 */
internal fun isRightToLeft(tag: String): Boolean {
    val parts = tag.split('-')
    val script = parts.getOrNull(1)?.takeIf { it.length == 4 && it.first().isLetter() }
    if (script != null) return script in rightToLeftScripts
    return parts.first() in rightToLeftLanguages
}