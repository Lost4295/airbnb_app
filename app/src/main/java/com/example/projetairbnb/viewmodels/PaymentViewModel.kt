package com.example.projetairbnb.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetairbnb.PaymentIntentRequest
import com.example.projetairbnb.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PaymentViewModel : ViewModel() {
    private val _paymentState = MutableStateFlow<PaymentState>(PaymentState.Ready)
    val paymentState: StateFlow<PaymentState> = _paymentState
    fun resetPayment() {
        _paymentState.value = PaymentState.Ready
    }
    fun startPayment() {
        if (_paymentState.value !is PaymentState.Ready) return
        viewModelScope.launch {
            _paymentState.value = PaymentState.Loading
            try {
                val response = createPaymentIntent() // Implement your network call to backend here
                val clientSecret = response.clientSecret
                val publishableKey = response.publishableKey
                _paymentState.value =
                    PaymentState.ClientSecretReceived(clientSecret, publishableKey)
            } catch (e: Exception) {
                _paymentState.value = PaymentState.Error(e.message ?: "Unknown error")
            }
        }
    }

    private suspend fun createPaymentIntent(): PaymentIntentResponse {
        val request = PaymentIntentRequest(amount = 1000, currency = "eur")
        return RetrofitInstance.api.createPaymentIntent(request)

    }

    fun onPaymentSuccess() {
        _paymentState.value = PaymentState.Success
    }

    fun onPaymentCancelled() {
        _paymentState.value = PaymentState.Ready
    }

    fun onPaymentFailed(errorMessage: String?) {
        _paymentState.value = PaymentState.Error(errorMessage ?: "Unknown error")
    }
}

sealed class PaymentState {
    data object Ready : PaymentState()
    data object Loading : PaymentState()
    data object Success : PaymentState()
    class Error(val message: String) : PaymentState()
    class ClientSecretReceived(
        val clientSecret: String?,
        val publishableKey: String?
    ) : PaymentState()
}

data class PaymentIntentResponse(
    val ephemeralKey: String,
    val clientSecret:String,
    val customer: String,
    val publishableKey: String
)