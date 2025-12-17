package com.example.projetairbnb.repositories

import android.net.http.NetworkException
import android.os.Build
import androidx.annotation.RequiresExtension

@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
class NoNetworkException(message: String?, cause: Throwable?= null) : NetworkException(message, cause) {
    override fun getErrorCode(): Int {
        return 500
    }

    override fun isImmediatelyRetryable(): Boolean {
        return false
    }
}