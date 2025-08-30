package com.aftab.interviewassignment.domain.repository

import com.aftab.interviewassignment.Resource
import com.aftab.interviewassignment.data.remote.CreateUserRequest
import com.aftab.interviewassignment.data.remote.UpdateUserRequest
import com.aftab.interviewassignment.domain.model.Users
import com.aftab.interviewassignment.domain.model.UsersItem

interface UserRepository {
    suspend fun getUsers(): Resource<Users>
    suspend fun getUserById(id: Int): Resource<UsersItem>
    suspend fun createUser(user: CreateUserRequest): Resource<UsersItem>
    suspend fun updateUser(id: Int, user: UpdateUserRequest): Resource<UsersItem>
    suspend fun deleteUser(id: Int): Resource<Unit>
}