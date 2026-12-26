@file:OptIn(ExperimentalWasmJsInterop::class)

package io.github.sudarshanmhasrup.localina

import kotlin.js.ExperimentalWasmJsInterop
import kotlin.js.js

internal actual fun installLanguageOverride() = overrideNavigatorLanguages()

private fun overrideNavigatorLanguages(): Unit = js(
    """{
        if (window.__localinaTest) return;
        window.__localinaTest = true;
        var languages = Object.getOwnPropertyDescriptor(Navigator.prototype, "languages");
        Object.defineProperty(Navigator.prototype, "languages", Object.assign({}, languages, {
            get: function () {
                return window.__customLocale ? [window.__customLocale] : languages.get.apply(this);
            }
        }));
    }"""
)