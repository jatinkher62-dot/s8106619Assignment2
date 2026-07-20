package com.example.fitnessappnew

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.rules.TestWatcher
import org.junit.runner.Description

/**
 * Replaces Android's Main dispatcher with a test dispatcher.
 *
 * ViewModels use viewModelScope, which normally requires Android's
 * main thread. This rule allows those coroutines to run in local tests.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    private val testDispatcher: TestDispatcher =
        StandardTestDispatcher()
) : TestWatcher() {

    override fun starting(description: Description) {
        super.starting(description)

        // Use the test dispatcher instead of Android's Main dispatcher.
        Dispatchers.setMain(testDispatcher)
    }

    override fun finished(description: Description) {
        super.finished(description)

        // Restore the normal dispatcher after each test.
        Dispatchers.resetMain()
    }
}