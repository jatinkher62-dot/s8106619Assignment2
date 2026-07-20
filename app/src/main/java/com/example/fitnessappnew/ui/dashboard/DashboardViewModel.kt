package com.example.fitnessappnew.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappnew.data.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Handles the business logic for the Dashboard screen.
 *
 * The ViewModel requests dashboard entities through AppRepository
 * and exposes loading, success and error states to HomeActivity.
 */
@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    /**
     * List of dynamic entities returned by the API.
     */
    private val _entities =
        MutableLiveData<List<Map<String, Any>>>(emptyList())

    val entities: LiveData<List<Map<String, Any>>> = _entities

    /**
     * Total number of entities reported by the API.
     */
    private val _entityTotal = MutableLiveData(0)
    val entityTotal: LiveData<Int> = _entityTotal

    /**
     * Controls the dashboard loading indicator.
     */
    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    /**
     * Contains a user-friendly API error message.
     */
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    /**
     * Retrieves dashboard data using the keypass received after login.
     */
    fun loadDashboard(keypass: String) {

        if (keypass.isBlank()) {
            _errorMessage.value = "The dashboard keypass is missing."
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                val response = repository.getDashboard(keypass)

                if (response.isSuccessful) {
                    val dashboardResponse = response.body()

                    if (dashboardResponse != null) {
                        _entities.value = dashboardResponse.entities
                        _entityTotal.value = dashboardResponse.entityTotal
                    } else {
                        _errorMessage.value =
                            "The server returned an empty dashboard."
                    }
                } else {
                    _errorMessage.value =
                        "Unable to load dashboard. Server code: ${response.code()}"
                }
            } catch (exception: Exception) {
                _errorMessage.value =
                    "Dashboard connection failed: ${exception.message ?: "Unknown error"}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}