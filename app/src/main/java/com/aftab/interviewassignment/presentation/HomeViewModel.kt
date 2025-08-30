package com.aftab.interviewassignment.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aftab.interviewassignment.Resource
import com.aftab.interviewassignment.data.remote.CreateUserRequest
import com.aftab.interviewassignment.data.remote.UpdateUserRequest
import com.aftab.interviewassignment.domain.model.Users
import com.aftab.interviewassignment.domain.model.UsersItem
import com.aftab.interviewassignment.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userRepository: UserRepository
): ViewModel() {

    private val _usersResponse = MutableStateFlow<Resource<Users>>(Resource.Idle)
    val usersResponse: StateFlow<Resource<Users>> = _usersResponse.asStateFlow()

    private val _userOperationResponse = MutableStateFlow<Resource<UsersItem>>(Resource.Idle)
    val userOperationResponse: StateFlow<Resource<UsersItem>> = _userOperationResponse.asStateFlow()

    private val _deleteResponse = MutableStateFlow<Resource<Unit>>(Resource.Idle)
    val deleteResponse: StateFlow<Resource<Unit>> = _deleteResponse.asStateFlow()

    private val _showCreateDialog = MutableStateFlow(false)
    val showCreateDialog: StateFlow<Boolean> = _showCreateDialog.asStateFlow()

    private val _showUpdateDialog = MutableStateFlow<UsersItem?>(null)
    val showUpdateDialog: StateFlow<UsersItem?> = _showUpdateDialog.asStateFlow()

    private val _showDeleteDialog = MutableStateFlow<UsersItem?>(null)
    val showDeleteDialog: StateFlow<UsersItem?> = _showDeleteDialog.asStateFlow()

    fun getUsers() {
        viewModelScope.launch {
            _usersResponse.value = Resource.Loading
            _usersResponse.value = userRepository.getUsers()
        }
    }

    fun createUser(name: String, email: String, password: String, number: String) {
        viewModelScope.launch {
            _userOperationResponse.value = Resource.Loading
            val createRequest = CreateUserRequest(name, email, password, number)
            val result = userRepository.createUser(createRequest)
            _userOperationResponse.value = result

            if (result is Resource.Success) {
                getUsers()
                hideCreateDialog()
            }
        }
    }

    fun updateUser(id: Int, name: String, email: String, password: String, number: String) {
        viewModelScope.launch {
            _userOperationResponse.value = Resource.Loading
            val updateRequest = UpdateUserRequest(name, email, password, number)
            val result = userRepository.updateUser(id, updateRequest)
            _userOperationResponse.value = result

            if (result is Resource.Success) {
                getUsers()
                hideUpdateDialog()
            }
        }
    }

    fun deleteUser(id: Int) {
        viewModelScope.launch {
            _deleteResponse.value = Resource.Loading
            val result = userRepository.deleteUser(id)
            _deleteResponse.value = result

            if (result is Resource.Success) {
                getUsers()
                hideDeleteDialog()
            }
        }
    }

    fun showCreateDialog() {
        _showCreateDialog.value = true
    }

    fun hideCreateDialog() {
        _showCreateDialog.value = false
        _userOperationResponse.value = Resource.Idle
    }

    fun showUpdateDialog(user: UsersItem) {
        _showUpdateDialog.value = user
    }

    fun hideUpdateDialog() {
        _showUpdateDialog.value = null
        _userOperationResponse.value = Resource.Idle
    }

    fun showDeleteDialog(user: UsersItem) {
        _showDeleteDialog.value = user
    }

    fun hideDeleteDialog() {
        _showDeleteDialog.value = null
        _deleteResponse.value = Resource.Idle
    }
}