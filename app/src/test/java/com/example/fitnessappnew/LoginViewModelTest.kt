package com.example.fitnessappnew

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.fitnessappnew.data.repository.AppRepository
import com.example.fitnessappnew.ui.login.LoginViewModel
import io.mockk.mockk
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * Local unit tests for LoginViewModel.
 *
 * These tests verify input validation without calling the real API.
 */
class LoginViewModelTest {

    /**
     * Makes LiveData execute immediately instead of asynchronously.
     */
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    /**
     * Provides a test version of Dispatchers.Main.
     */
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var repository: AppRepository
    private lateinit var viewModel: LoginViewModel

    @Before
    fun setup() {

        // A relaxed mock returns safe default values when possible.
        repository = mockk(relaxed = true)

        viewModel = LoginViewModel(repository)
    }

    /**
     * Tests that an empty student ID is rejected.
     */
    @Test
    fun `empty username displays student ID error`() {

        viewModel.login(
            username = "",
            password = "Jatin"
        )

        assertEquals(
            "Please enter your student ID.",
            viewModel.errorMessage.value
        )

        assertFalse(viewModel.isLoading.value ?: true)
    }

    /**
     * Tests that an empty first name is rejected.
     */
    @Test
    fun `empty password displays first name error`() {

        viewModel.login(
            username = "s8106619",
            password = ""
        )

        assertEquals(
            "Please enter your first name.",
            viewModel.errorMessage.value
        )

        assertFalse(viewModel.isLoading.value ?: true)
    }

    /**
     * Tests that spaces are treated as empty input.
     */
    @Test
    fun `blank username containing spaces displays error`() {

        viewModel.login(
            username = "   ",
            password = "Jatin"
        )

        assertEquals(
            "Please enter your student ID.",
            viewModel.errorMessage.value
        )
    }
}