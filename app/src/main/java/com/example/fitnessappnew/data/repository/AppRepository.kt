package com.example.fitnessappnew.data.repository

import com.example.fitnessappnew.data.api.ApiService
import com.example.fitnessappnew.data.model.DashboardResponse
import com.example.fitnessappnew.data.model.LoginRequest
import com.example.fitnessappnew.data.model.LoginResponse
import retrofit2.Response
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository responsible for communicating with the API service.
 *
 * Activities and ViewModels should not directly access Retrofit.
 * They communicate with this repository instead.
 */
@Singleton
class AppRepository @Inject constructor(
    private val apiService: ApiService
) {

    /**
     * Sends the student's login details to the Sydney API.
     */
    suspend fun login(
        username: String,
        password: String
    ): Response<LoginResponse> {

        val request = LoginRequest(
            username = username,
            password = password
        )

        return apiService.login(request)
    }

    /**
     * Retrieves all dashboard entities using the supplied keypass.
     */
    suspend fun getDashboard(
        keypass: String
    ): Response<DashboardResponse> {

        return apiService.getDashboard(keypass)
    }
}