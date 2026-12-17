package com.streaming.core.network.error

import com.streaming.core.common.result.AppError
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

object NetworkErrorMapper {
    fun map(throwable: Throwable): AppError = when (throwable) {
        is SocketTimeoutException -> AppError.Timeout()
        is UnknownHostException -> AppError.Network()
        is IOException -> AppError.Network(throwable.message ?: "Network error")
        is HttpException -> when (throwable.code()) {
            401 -> AppError.Unauthorized()
            403 -> AppError.Forbidden()
            404 -> AppError.NotFound()
            else -> AppError.Server(throwable.code())
        }
        else -> AppError.Unknown(throwable.message ?: "Unknown error")
    }
}
