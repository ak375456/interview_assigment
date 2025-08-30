package com.aftab.interviewassignment

sealed class Resource<out T> {
    data class Success<out T>(val data:T):Resource<T>()
    data class Error(val errorMessage:String):Resource<Nothing>()
    object Loading:Resource<Nothing>()
    object Idle:Resource<Nothing>()
}