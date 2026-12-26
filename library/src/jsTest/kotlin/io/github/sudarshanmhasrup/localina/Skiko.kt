@file:JsModule("./js-reexport-symbols.mjs")
@file:JsNonModule

package io.github.sudarshanmhasrup.localina

import kotlin.js.Promise

/** The module that loads Skiko, the engine Compose draws with. */
@JsName("api")
internal external object SkikoApi {
    val awaitSkiko: Promise<Any?>
}