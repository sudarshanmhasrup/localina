package io.github.sudarshanmhasrup.localina

import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.v2.runComposeUiTest
import kotlinx.coroutines.test.TestResult

@OptIn(ExperimentalTestApi::class)
internal actual fun runLocalinaTest(block: suspend ComposeUiTest.() -> Unit): TestResult =
    SkikoApi.awaitSkiko.then { runComposeUiTest(block = block) }.unsafeCast<TestResult>()