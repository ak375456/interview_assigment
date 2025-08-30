package com.aftab.interviewassignment.data.repository

import com.aftab.interviewassignment.Resource
import com.aftab.interviewassignment.data.remote.ApiService
import com.aftab.interviewassignment.data.remote.CreateUserRequest
import com.aftab.interviewassignment.data.remote.UpdateUserRequest
import com.aftab.interviewassignment.domain.model.Users
import com.aftab.interviewassignment.domain.model.UsersItem
import com.aftab.interviewassignment.domain.repository.UserRepository
import javax.inject.Inject

class ApiRepositoryImpl @Inject constructor(
    private val apiService: ApiService
): UserRepository {

    override suspend fun getUsers(): Resource<Users> {
        return try {
            val response = apiService.getUsers()
            if (response.isSuccessful) {
                response.body()?.let { users ->
                    Resource.Success(users)
                } ?: Resource.Error("Unknown Error")
            } else {
                Resource.Error("Error: ${response.code()}. Message: ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage}. Message: ${e.message}")
        }
    }

    override suspend fun getUserById(id: Int): Resource<UsersItem> {
        return try {
            val response = apiService.getUserById(id)
            if (response.isSuccessful) {
                response.body()?.let { user ->
                    Resource.Success(user)
                } ?: Resource.Error("User not found")
            } else {
                Resource.Error("Error: ${response.code()}. Message: ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage}. Message: ${e.message}")
        }
    }

    override suspend fun createUser(user: CreateUserRequest): Resource<UsersItem> {
        return try {
            val response = apiService.createUser(user)
            if (response.isSuccessful) {
                response.body()?.let { createdUser ->
                    Resource.Success(createdUser)
                } ?: Resource.Error("Failed to create user")
            } else {
                Resource.Error("Error: ${response.code()}. Message: ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage}. Message: ${e.message}")
        }
    }

    override suspend fun updateUser(id: Int, user: UpdateUserRequest): Resource<UsersItem> {
        return try {
            val response = apiService.updateUser(id, user)
            if (response.isSuccessful) {
                response.body()?.let { updatedUser ->
                    Resource.Success(updatedUser)
                } ?: Resource.Error("Failed to update user")
            } else {
                Resource.Error("Error: ${response.code()}. Message: ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage}. Message: ${e.message}")
        }
    }

    override suspend fun deleteUser(id: Int): Resource<Unit> {
        return try {
            val response = apiService.deleteUser(id)
            if (response.isSuccessful) {
                Resource.Success(Unit)
            } else {
                Resource.Error("Error: ${response.code()}. Message: ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage}. Message: ${e.message}")
        }
    }
}