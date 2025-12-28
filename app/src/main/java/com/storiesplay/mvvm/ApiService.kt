package com.storiesplay.mvvm
import com.storiesplay.screens.Loginscreen.LoginRequest
import com.storiesplay.screens.Loginscreen.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("api/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>
}
