package com.example.fitnessappnew.data.model

/**
 * Represents the JSON body sent to the Sydney authentication endpoint.
 *
 * Example request:
 * {
 *   "username": "Jatin",
 *   "password": "s8106619"
 * }
 */
data class LoginRequest(
    val username: String,
    val password: String
)