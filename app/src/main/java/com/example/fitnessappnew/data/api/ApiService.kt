package com.example.fitnessappnew.data.api

import com.example.fitnessappnew.data.model.DashboardResponse
import com.example.fitnessappnew.data.model.LoginRequest
import com.example.fitnessappnew.data.model.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * Defines the API endpoints used by the application.
 */
interface ApiService {

    /**
     * Authenticates a student from the Sydney campus.
     *
     * Complete URL:
     * https://nit3213api.onrender.com/sydney/auth
     */
    @POST("sydney/auth")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    /**
     * Retrieves dashboard entities using the keypass received after login.
     */
    @GET("dashboard/{keypass}")
    suspend fun getDashboard(
        @Path("keypass") keypass: String
    ): Response<DashboardResponse>
}