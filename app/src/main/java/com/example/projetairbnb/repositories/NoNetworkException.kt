package com.example.projetairbnb.repositories

import android.net.http.NetworkException

class NoNetworkException(message: String?, cause: Throwable?= null) : NetworkException(message, cause) {
    override fun getErrorCode(): Int {
        return 500
    }

    override fun isImmediatelyRetryable(): Boolean {
        return false
    }
}