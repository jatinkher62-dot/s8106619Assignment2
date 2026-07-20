package com.example.fitnessappnew

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.fitnessappnew.data.repository.AppRepository
import com.example.fitnessappnew.ui.dashboard.DashboardViewModel
import io.mockk.mockk
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * Local unit tests for DashboardViewModel.
 *
 * These tests verify keypass validation and the ViewModel's
 * initial state without making a real network request.
 */
class DashboardViewModelTest {

    /**
     * Runs LiveData changes immediately during testing.
     */
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    /**
     * Replaces Android's Main dispatcher during tests.
     */
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var repository: AppRepository
    private lateinit var viewModel: DashboardViewModel

    @Before
    fun setup() {

        repository = mockk(relaxed = true)

        viewModel = DashboardViewModel(repository)
    }

    /**
     * The Dashboard cannot make an API request without a keypass.
     */
    @Test
    fun `empty keypass displays missing keypass error`() {

        viewModel.loadDashboard("")

        assertEquals(
            "The dashboard keypass is missing.",
            viewModel.errorMessage.value
        )

        assertFalse(viewModel.isLoading.value ?: true)
    }

    /**
     * Confirms that the Dashboard starts with an empty entity list.
     */
    @Test
    fun `dashboard initially contains no entities`() {

        assertEquals(
            emptyList<Map<String, Any>>(),
            viewModel.entities.value
        )
    }

    /**
     * Confirms that the initial entity count is zero.
     */
    @Test
    fun `dashboard initially has zero entity total`() {

        assertEquals(
            0,
            viewModel.entityTotal.value
        )
    }
}