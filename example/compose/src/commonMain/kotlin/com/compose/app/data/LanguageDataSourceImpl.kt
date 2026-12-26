package com.compose.app.data

import com.compose.app.domain.model.Language
import io.github.sudarshanmhasrup.localina.api.LocaleUpdater
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

internal class LanguageDataSourceImpl : LanguageDataSource {
    // Localina remembers the language from the last run
    private val selectedLocale = LocaleUpdater.currentLocale ?: "en"

    private val languageList = MutableStateFlow(
        value = listOf(
            Language(
                name = "English",
                message = "Use this app in English.",
                locale = "en",
                isSelected = selectedLocale == "en"
            ),
            Language(
                name = "Hindi",
                message = "इस ऐप का उपयोग हिंदी में करें।",
                locale = "hi",
                isSelected = selectedLocale == "hi"
            ),
            Language(
                name = "Marathi",
                message = "हे अ‍ॅप मराठीत वापरा.",
                locale = "mr",
                isSelected = selectedLocale == "mr"
            )
        )
    )

    override fun getLanguages(): StateFlow<List<Language>> {
        return languageList
    }

    override fun updateSelectedLanguage(language: Language) {
        languageList.update { value ->
            value.map {
                if (it.locale == language.locale) {
                    language.copy(isSelected = true)
                } else {
                    it.copy(isSelected = false)
                }
            }
        }
    }
}