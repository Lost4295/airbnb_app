package com.example.projetairbnb.ui.screens.authentication

import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.R
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.auth.userProfileChangeRequest

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun LoginSignupScreen(
    onSuccessLogin: (FirebaseUser) -> Unit,
    modifier: Modifier = Modifier
) {
    var isLoginSelected by remember { mutableStateOf(true) }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var firstname by remember { mutableStateOf("") }
    var lastname by remember { mutableStateOf("") }

    LaunchedEffect(key1 = isLoginSelected) {
        email = ""
        password = ""
        firstname = ""
        lastname = ""
    }

    val context = LocalContext.current

    val cardWidthDp: Dp = 360.dp
    val tabColor = Color(0xFF1E88E5)

    val underlineOffset by animateDpAsState(
        targetValue = if (isLoginSelected) 0.dp else cardWidthDp / 2,
        animationSpec = tween(durationMillis = 300)
    )

    val dragThresholdPx = with(LocalDensity.current) { 80.dp.toPx() }
    var accumulatedDrag by remember { mutableFloatStateOf(0f) }
    val colors = AirbnbTheme.colors
    Surface(modifier = Modifier.background(colors.surface)) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .width(cardWidthDp)
                    .clip(RoundedCornerShape(12.dp))
                    .pointerInput(Unit) {
                        detectHorizontalDragGestures(
                            onDragStart = { accumulatedDrag = 0f },
                            onHorizontalDrag = { change, dragAmount ->
                                accumulatedDrag += dragAmount
                                change.consume()
                            },
                            onDragEnd = {
                                if (accumulatedDrag > dragThresholdPx) isLoginSelected = true
                                else if (accumulatedDrag < -dragThresholdPx) isLoginSelected = false
                                accumulatedDrag = 0f
                            },
                            onDragCancel = { accumulatedDrag = 0f }
                        )
                    }
                    .padding(horizontal = 20.dp, vertical = 12.dp)
                    .fillMaxHeight()
            ) {

                Spacer(modifier = Modifier.weight(0.10f))

                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo),
                        contentDescription = "Logo",
                        modifier = Modifier.size(120.dp)
                    )

                    Text(
                        text = "Gimme Dat Bed",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.weight(0.10f))

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(4.dp)
                            .clickableWithoutIndication { isLoginSelected = true },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "LOGIN",
                            fontSize = if (isLoginSelected) 30.sp else 22.sp,
                            fontWeight = if (isLoginSelected) FontWeight.Bold else FontWeight.Normal,
                            color = tabColor,
                            textDecoration = if (isLoginSelected) TextDecoration.Underline else TextDecoration.None,
                            textAlign = TextAlign.Center
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(4.dp)
                            .clickableWithoutIndication { isLoginSelected = false },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "SIGNUP",
                            fontSize = if (!isLoginSelected) 30.sp else 22.sp,
                            fontWeight = if (!isLoginSelected) FontWeight.Bold else FontWeight.Normal,
                            color = tabColor,
                            textDecoration = if (!isLoginSelected) TextDecoration.Underline else TextDecoration.None,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .width(cardWidthDp - 40.dp)
                        .height(8.dp)
                        .padding(top = 8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .offset(x = underlineOffset)
                            .width((cardWidthDp - 40.dp) / 2)
                            .height(8.dp)
                            .padding(horizontal = 6.dp)
                            .background(color = tabColor, shape = RoundedCornerShape(12.dp))
                    )
                }

                Spacer(modifier = Modifier.height(25.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.5f)
                ) {
                    AnimatedContent(
                        targetState = isLoginSelected,
                        transitionSpec = {
                            if (targetState) {
                                ContentTransform(
                                    targetContentEnter = slideInHorizontally(
                                        initialOffsetX = { fullWidth -> -fullWidth },
                                        animationSpec = tween(300)
                                    ),
                                    initialContentExit = slideOutHorizontally(
                                        targetOffsetX = { fullWidth -> fullWidth },
                                        animationSpec = tween(300)
                                    )
                                )
                            } else {
                                ContentTransform(
                                    targetContentEnter = slideInHorizontally(
                                        initialOffsetX = { fullWidth -> fullWidth },
                                        animationSpec = tween(300)
                                    ),
                                    initialContentExit = slideOutHorizontally(
                                        targetOffsetX = { fullWidth -> -fullWidth },
                                        animationSpec = tween(300)
                                    )
                                )
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    ) { targetIsLogin ->
                        if (targetIsLogin) {
                            LoginForm(
                                email = email,
                                onEmailChange = { email = it },
                                password = password,
                                onPasswordChange = { password = it },
                                modifier = Modifier.fillMaxWidth()
                            )
                        } else {
                            SignupForm(
                                email = email,
                                onEmailChange = { email = it },
                                password = password,
                                onPasswordChange = { password = it },
                                firstname = firstname,
                                onFirstnameChange = { firstname = it },
                                lastname = lastname,
                                onLastnameChange = { lastname = it },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(0.05f))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = {
                            if (isLoginSelected) {
                                if (email.isBlank() || password.isBlank()) {
                                    Toast.makeText(
                                        context,
                                        "Email and password required",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    return@Button
                                }
                                Firebase.auth.signInWithEmailAndPassword(email.trim(), password)
                                    .addOnCompleteListener { task ->
                                        if (task.isSuccessful) {
                                            val user = Firebase.auth.currentUser
                                            Toast.makeText(
                                                context,
                                                "Login successful!",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                            onSuccessLogin(user!!)
                                        } else {
                                            Toast.makeText(
                                                context,
                                                task.exception?.message ?: "Login failed",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                            } else {
                                if (email.isBlank() || password.isBlank() || firstname.isBlank() || lastname.isBlank()) {
                                    Toast.makeText(
                                        context,
                                        "All fields are required",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    return@Button
                                }
                                Firebase.auth.createUserWithEmailAndPassword(email.trim(), password)
                                    .addOnCompleteListener { task ->
                                        if (task.isSuccessful) {
                                            val user = Firebase.auth.currentUser
                                            val fullName = "$firstname $lastname".trim()
                                            if (user != null) {
                                                val profileUpdates = userProfileChangeRequest {
                                                    displayName = fullName
                                                }

                                                user.updateProfile(profileUpdates)
                                                    .addOnCompleteListener { updateTask ->
                                                        if (updateTask.isSuccessful) {
                                                            Toast.makeText(
                                                                context,
                                                                "Signup successful! Welcome $firstname",
                                                                Toast.LENGTH_SHORT
                                                            ).show()
                                                        }
                                                        onSuccessLogin(user)
                                                    }
                                            } else {
                                                Toast.makeText(
                                                    context,
                                                    "Account created",
                                                    Toast.LENGTH_SHORT
                                                )
                                                    .show()
                                                isLoginSelected = true
                                            }
                                        } else {
                                            Toast.makeText(
                                                context,
                                                task.exception?.message ?: "Signup failed",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                            }

                        },
                        modifier = Modifier
                            .fillMaxWidth(0.9f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
                    ) {
                        Text(
                            text = if (isLoginSelected) "LOGIN" else "SIGNUP",
                            color = Color.White
                        )
                    }
                }
                Spacer(modifier = Modifier.weight(0.15f))
            }
        }
    }
}

@Composable
private fun Modifier.clickableWithoutIndication(onClick: () -> Unit): Modifier =
    this.then(Modifier.pointerInput(Unit) {
        detectTapGestures { onClick() }
    })
