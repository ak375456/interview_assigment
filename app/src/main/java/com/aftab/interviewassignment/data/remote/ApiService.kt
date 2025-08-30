package com.aftab.interviewassignment.data.remote

import com.aftab.interviewassignment.domain.model.Users
import com.aftab.interviewassignment.domain.model.UsersItem
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @GET("users")
    suspend fun getUsers(): Response<Users>

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") id: Int): Response<UsersItem>

    @POST("users")
    suspend fun createUser(@Body user: CreateUserRequest): Response<UsersItem>

    @PUT("users/{id}")
    suspend fun updateUser(
        @Path("id") id: Int,
        @Body user: UpdateUserRequest
    ): Response<UsersItem>

    @DELETE("users/{id}")
    suspend fun deleteUser(@Path("id") id: Int): Response<Unit>
}

// Request models for API calls
data class CreateUserRequest(
    val name: String,
    val email: String,
    val password: String,
    val number: String
)

data class UpdateUserRequest(
    val name: String,
    val email: String,
    val password: String,
    val number: String
)