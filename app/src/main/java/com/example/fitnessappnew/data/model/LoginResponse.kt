package com.example.fitnessappnew.data.model

/**
 * Represents a successful response from the authentication API.
 *
 * The returned keypass is required to request the dashboard data.
 */
data class LoginResponse(
    val keypass: String
)