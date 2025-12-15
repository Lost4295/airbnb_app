package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.repositories.FirebaseChatRepository
import com.example.projetairbnb.viewmodels.PaymentState
import com.example.projetairbnb.viewmodels.PaymentViewModel
import com.stripe.android.PaymentConfiguration
import com.stripe.android.paymentsheet.PaymentSheet

@Composable
fun PaymentScreen(
    viewModel: PaymentViewModel,
    paymentSheet: PaymentSheet,
    onPaymentSuccess: () -> Unit,
    onPaymentFailure: (String) -> Unit,
    amount:Int,
) {
    val context = LocalContext.current
    val paymentState by viewModel.paymentState.collectAsState()


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (paymentState) {
            is PaymentState.Loading -> CircularProgressIndicator()
            is PaymentState.Success -> {
                LaunchedEffect(Unit) {

                    onPaymentSuccess()
                }
                Text("Payment Successful!")
            }
            is PaymentState.Error -> {
                val errorMessage = (paymentState as PaymentState.Error).message
                LaunchedEffect(errorMessage) {
                    onPaymentFailure(errorMessage)
                }
                Text("Payment Failed: $errorMessage")
            }

            is PaymentState.Ready -> {
                Button(onClick = {
                    viewModel.startPayment(amount = amount)
                }) {
                    Text("Pay Now")
                }
            }

            is PaymentState.ClientSecretReceived -> {
                LaunchedEffect(paymentState) {
                    (paymentState as PaymentState.ClientSecretReceived).clientSecret?.let { clientSecret ->
                        paymentSheet.presentWithPaymentIntent(
                            paymentIntentClientSecret = clientSecret,
                            configuration = PaymentSheet.Configuration(
                                merchantDisplayName = "GimmeDatBed Inc.",
                                allowsDelayedPaymentMethods = true
                            )
                        )
                        (paymentState as PaymentState.ClientSecretReceived).publishableKey?.let { publishableKey ->
                            PaymentConfiguration.init(context, publishableKey)
                        }
                    }
                }
            }
        }
    }
}
