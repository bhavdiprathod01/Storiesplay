package com.storiesplay.mvvm

import com.storiesplay.screens.Loginscreen.LoginRequest
import com.storiesplay.screens.Loginscreen.LoginResponse

class AuthRepository {

    suspend fun login(email: String, password: String): Result<LoginResponse> {
        return try {
            val response = RetrofitClient.api.login(
                LoginRequest(email, password)
            )

            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Login failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
