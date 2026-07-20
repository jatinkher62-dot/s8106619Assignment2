package com.example.fitnessappnew.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappnew.data.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Handles the login business logic.
 *
 * The Activity sends the username and password to this ViewModel.
 * The ViewModel communicates with the repository and exposes the result
 * through LiveData.
 */
@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    // Indicates whether an API request is currently running.
    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    // Contains the keypass returned after a successful login.
    private val _loginSuccess = MutableLiveData<String?>()
    val loginSuccess: LiveData<String?> = _loginSuccess

    // Contains a user-friendly error message.
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    /**
     * Validates the input and sends the login request.
     */
    fun login(username: String, password: String) {

        val cleanUsername = username.trim()
        val cleanPassword = password.trim()

        if (cleanUsername.isEmpty()) {
            _errorMessage.value = "Please enter your student ID."
            return
        }

        if (cleanPassword.isEmpty()) {
            _errorMessage.value = "Please enter your first name."
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                val response = repository.login(
                    username = cleanUsername,
                    password = cleanPassword
                )

                if (response.isSuccessful) {
                    val keypass = response.body()?.keypass

                    if (!keypass.isNullOrBlank()) {
                        _loginSuccess.value = keypass
                    } else {
                        _errorMessage.value =
                            "Login succeeded, but no keypass was returned."
                    }
                } else {
                    val serverMessage = response.errorBody()?.string()

                    _errorMessage.value = when (response.code()) {
                        400 -> "Invalid request. Check the entered details."
                        401 -> "Incorrect username or student ID."
                        404 -> "University API is temporarily unavailable. Please try again later."
                        503 -> "The university server is starting. Please wait and try again."
                        else -> "Login failed. Server code: ${response.code()}\n$serverMessage"
                    }
                }
            } catch (exception: Exception) {
                _errorMessage.value =
                    "Unable to connect to the server. Check your internet connection."
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Clears the current error after it has been displayed.
     */
    fun clearError() {
        _errorMessage.value = null
    }

    /**
     * Clears the successful login result after navigation.
     */
    fun clearLoginSuccess() {
        _loginSuccess.value = null
    }
}