package com.example.myapplication.core.util

sealed class NetworkResult<out T> {

    object Loading : NetworkResult<Nothing>()               //singleton
    data class Success<T>(val data :T) : NetworkResult<T>()     // data funsions extra can use
    data class Error(val msg:String) : NetworkResult<Nothing>()

}