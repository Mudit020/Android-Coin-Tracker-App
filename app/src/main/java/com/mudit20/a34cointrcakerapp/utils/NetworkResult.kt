package com.mudit20.a34cointrcakerapp.utils

sealed class NetworkResult<T>(// this selead is used for paticulaar result
    val data:T?=null,
    val message:String?=null
 ){
    class Success<T>(data:T):NetworkResult<T>(data)
    class Error<T>(message:String?,data:T?=null):NetworkResult<T>(data,message)
    data object Loading:NetworkResult<Nothing>()
}