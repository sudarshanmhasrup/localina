package io.github.sudarshanmhasrup.localina

import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import kotlinx.coroutines.test.TestResult

/** Runs a UI test once Compose can draw. Only the JavaScript target has to wait for that. */
@OptIn(ExperimentalTestApi::class)
internal expect fun runLocalinaTest(block: suspend ComposeUiTest.() -> Unit): TestResult