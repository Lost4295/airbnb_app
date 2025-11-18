package com.example.projetairbnb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.projetairbnb.ui.theme.ProjetAirBnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.viewmodels.PaymentViewModel
import com.stripe.android.paymentsheet.PaymentSheet
import com.stripe.android.paymentsheet.PaymentSheet.Builder
import com.stripe.android.paymentsheet.PaymentSheetResult


class MainActivity : ComponentActivity() {
    private lateinit var paymentSheet: PaymentSheet
    private val viewModel: ApartmentViewModel by viewModels()
    private val paymentViewModel: PaymentViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        paymentSheet = Builder(::onPaymentResult).build(this)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjetAirBnbTheme {
                NavGraph(viewModel, paymentViewModel, paymentSheet)
            }
        }
    }
    override fun onResume() {
        super.onResume()
        paymentViewModel.startPayment()
    }

    private fun onPaymentResult(paymentSheetResult: PaymentSheetResult) {
        when (paymentSheetResult) {
            is PaymentSheetResult.Completed -> {
                // Handle successful payment
                paymentViewModel.onPaymentSuccess()
            }

            is PaymentSheetResult.Canceled -> {
                // Handle payment cancellation
                paymentViewModel.onPaymentCancelled()
            }

            is PaymentSheetResult.Failed -> {
                // Handle payment failure
                paymentViewModel.onPaymentFailed(paymentSheetResult.error.message)
            }
        }
    }
}
