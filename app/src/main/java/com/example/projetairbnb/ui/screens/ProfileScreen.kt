package com.example.projetairbnb.ui.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.projetairbnb.R
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.Destinations
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.auth.EmailAuthProvider

@Composable
fun ProfileScreen(viewModel: ApartmentViewModel,
                  navController: NavController,
                  onSearch: () -> Unit,
                  onRent: () ->Unit,
                  onMessagerie: () ->Unit,
                  onProfile: () ->Unit,
) {

    val colors = AirbnbTheme.colors
    var showInformationModal by remember { mutableStateOf(false) }
    var showPasswordConfirmationModal by remember { mutableStateOf(false) }
    var showChangePasswordModal by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier.background(colors.surface)
            ) {

            }
        },
        bottomBar = {
            Footer(
                onSearchButton = onSearch,
                onRentButton = onRent,
                onMessagerieButton = onMessagerie,
                onProfileButton = onProfile
            )
        },
        containerColor = colors.background
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = colors.surface
        ) {

            val userId = Firebase.auth.currentUser?.uid
            val displayName = Firebase.auth.currentUser?.displayName
            val firstName = displayName?.split(" ")?.firstOrNull()
            val lastname = displayName?.split(" ")?.lastOrNull()
            val email = Firebase.auth.currentUser?.email

            var editedEmail by remember { mutableStateOf(email ?: "") }
            var editedFirstname by remember { mutableStateOf(firstName ?: "") }
            var editedLastname by remember { mutableStateOf(lastname ?: "") }

            var oldPassword by remember { mutableStateOf("") }
            var newPassword by remember { mutableStateOf("") }
            var confirmNewPassword by remember { mutableStateOf("") }

            var passwordForReauth by remember { mutableStateOf("") }

            val context = LocalContext.current

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(30.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        text = "Profile",
                        fontWeight = FontWeight.Bold,
                        textDecoration = TextDecoration.Underline,
                        fontSize = 26.sp
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Box (
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ){
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.logo),
                                contentDescription = "Logo",
                                modifier = Modifier.size(120.dp)
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Button(
                                onClick = { /* edit photo*/ },
                                modifier = Modifier
                                    .size(width = 140.dp, height = 44.dp),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
                            ) {
                                Text(text = "Edit photo")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 4.dp)
                    ) {
                        Text("User Id : $userId")
                        Text("Email : $email")
                        Text("Firstname : $firstName")
                        Text("Lastname : $lastname")
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { showInformationModal = true },
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
                        ) {
                            Text(text = "Edit informations")
                        }

                        Spacer(modifier = Modifier.height(0.dp).weight(0.05f))

                        Button(
                            onClick = {
                                showChangePasswordModal = true
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
                        ) {
                            Text(text = "Edit password")
                        }
                    }
                }

                Button(
                    onClick = {
                        Firebase.auth.signOut()
                        navController.navigate(Destinations.AUTH) {
                            popUpTo("auth") { inclusive = true }
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 30.dp)
                        .height(48.dp)
                        .fillMaxWidth(0.6f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                ) {
                    Text(
                        text = "Sign Out",
                        fontSize = 20.sp,
                        color = Color.White
                    )
                }
            }


            // -------------------------------------------------------------------- \\
            // --- Modal edit personal informations (email, firstname, lastname --- \\
            // -------------------------------------------------------------------- \\


            if (showInformationModal) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0x80000000))
                        .clickable(
                            onClick = {},
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        )
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth(0.88f)
                            .fillMaxHeight(0.75f)
                            .padding(12.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF6F0E3),
                        shadowElevation = 8.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "Edit informations",
                                    fontSize = 30.sp,
                                    fontWeight = FontWeight.Bold,
                                    textDecoration = TextDecoration.Underline
                                )

                                Spacer(modifier = Modifier.height(20.dp))

                                Column(
                                    horizontalAlignment = Alignment.Start
                                ) {

                                    Text(text = "Email", fontSize = 22.sp)
                                    BasicTextField(
                                        value = editedEmail,
                                        onValueChange = { editedEmail = it },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color.White, RoundedCornerShape(8.dp))
                                            .padding(12.dp)
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(text = "Firstname", fontSize = 22.sp)
                                    BasicTextField(
                                        value = editedFirstname,
                                        onValueChange = { editedFirstname = it },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color.White, RoundedCornerShape(8.dp))
                                            .padding(12.dp)
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(text = "Lastname", fontSize = 22.sp)
                                    BasicTextField(
                                        value = editedLastname,
                                        onValueChange = {editedLastname = it },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color.White, RoundedCornerShape(8.dp))
                                            .padding(12.dp)
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Button(
                                    onClick = { showInformationModal = false },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(36.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                                ) {
                                    Text(text = "Cancel")
                                }

                                Spacer(modifier = Modifier.weight(0.05f))

                                Button(
                                    onClick = {
                                        val user = Firebase.auth.currentUser!!
                                        val newEmail = editedEmail.trim()
                                        val newFirstname = editedFirstname.trim()
                                        val newLastname = editedLastname.trim()

                                        val oldEmail = email
                                        val oldFirstname = firstName
                                        val oldLastname = lastname

                                        val needEmailUpdate = newEmail.isNotEmpty() && newEmail != oldEmail
                                        val needNameUpdate = (newFirstname != oldFirstname) || (newLastname != oldLastname)

                                        if (!needEmailUpdate && !needNameUpdate) {
                                            return@Button
                                        }

                                        if (needNameUpdate) {
                                            val newDisplayName = "$newFirstname $newLastname"
                                            val profileUpdates = UserProfileChangeRequest.Builder()
                                                .setDisplayName(newDisplayName)
                                                .build()

                                            user.updateProfile(profileUpdates).addOnCompleteListener {
                                                Toast.makeText(context, "Update saved", Toast.LENGTH_SHORT).show()
                                                showInformationModal = false
                                            }

                                            return@Button
                                        }

                                        if (needEmailUpdate) {
                                            showPasswordConfirmationModal = true
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(36.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
                                ) {
                                    Text(text = "Validate")
                                }
                            }
                        }
                    }
                }
            }

            // -------------------------------------------------------------------- \\
            // -------------- Modal confirm password for edit email --------------- \\
            // -------------------------------------------------------------------- \\

            if (showPasswordConfirmationModal) {

                showInformationModal = false

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0x80000000))
                        .clickable(
                            onClick = {},
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        )
                )

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .padding(12.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF6F0E3),
                        shadowElevation = 8.dp
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Confirm password",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Text(text = "Enter your password to confirm email change")

                            Spacer(modifier = Modifier.height(10.dp))

                            BasicTextField(
                                value = passwordForReauth,
                                onValueChange = { passwordForReauth = it },
                                visualTransformation = PasswordVisualTransformation(),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFF0F0F0), RoundedCornerShape(8.dp))
                                    .padding(12.dp)
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Button(
                                    onClick = {
                                        showPasswordConfirmationModal = false
                                        passwordForReauth = ""
                                        showInformationModal = true
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(36.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                                ) {
                                    Text("Cancel")
                                }

                                Spacer(modifier = Modifier.width(10.dp))

                                Button(
                                    onClick = {
                                        val user = Firebase.auth.currentUser!!
                                        val emailCredentials = EmailAuthProvider.getCredential(user.email!!, passwordForReauth)

                                        user.reauthenticate(emailCredentials).addOnCompleteListener { rea ->
                                            if (!rea.isSuccessful) {
                                                Toast.makeText(
                                                    context,
                                                    "Wrong password",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                                return@addOnCompleteListener
                                            }

                                            user.verifyBeforeUpdateEmail(editedEmail)
                                                .addOnSuccessListener {
                                                    Toast.makeText(
                                                        context,
                                                        "Mail sent to $editedEmail. Validate it to complete the edit.",
                                                        Toast.LENGTH_LONG
                                                    ).show()

                                                    passwordForReauth = ""
                                                    showPasswordConfirmationModal = false
                                                    showInformationModal = false
                                                }
                                                .addOnFailureListener { e ->
                                                    Toast.makeText(
                                                        context,
                                                        "Unable to sent email to $editedEmail",
                                                        Toast.LENGTH_LONG
                                                    ).show()
                                                }
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(36.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
                                ) {
                                    Text("Confirm")
                                }
                            }
                        }
                    }
                }
            }

            // -------------------------------------------------------------------- \\
            // ----------------------- Modal edit password ------------------------ \\
            // -------------------------------------------------------------------- \\

            if (showChangePasswordModal) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0x80000000))
                        .clickable(
                            onClick = {},
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        )
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth(0.88f)
                            .fillMaxHeight(0.75f)
                            .padding(12.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF6F0E3),
                        shadowElevation = 8.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "Edit password",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    textDecoration = TextDecoration.Underline
                                )

                                Spacer(modifier = Modifier.height(20.dp))

                                Column(
                                    horizontalAlignment = Alignment.Start
                                ) {

                                    Text(text = "Current password", fontSize = 22.sp)
                                    BasicTextField(
                                        value = oldPassword,
                                        onValueChange = { oldPassword = it },
                                        visualTransformation = PasswordVisualTransformation(),
                                        singleLine = true,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color.White, RoundedCornerShape(8.dp))
                                            .padding(12.dp)
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(text = "New password", fontSize = 22.sp)
                                    BasicTextField(
                                        value = newPassword,
                                        onValueChange = { newPassword = it },
                                        visualTransformation = PasswordVisualTransformation(),
                                        singleLine = true,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color.White, RoundedCornerShape(8.dp))
                                            .padding(12.dp)
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(text = "Confirm new password", fontSize = 22.sp)
                                    BasicTextField(
                                        value = confirmNewPassword,
                                        onValueChange = { confirmNewPassword = it },
                                        visualTransformation = PasswordVisualTransformation(),
                                        singleLine = true,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color.White, RoundedCornerShape(8.dp))
                                            .padding(12.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                            ) {
                                Button(
                                    onClick = {
                                        oldPassword = ""
                                        newPassword = ""
                                        confirmNewPassword = ""
                                        showChangePasswordModal = false
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(36.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                                ) {
                                    Text("Cancel")
                                }

                                Spacer(modifier = Modifier.width(10.dp))

                                Button(
                                    onClick = {
                                        val user = Firebase.auth.currentUser!!
                                        val currentEmail: String = user.email ?: ""

                                        if (oldPassword.isBlank() || newPassword.isBlank() || confirmNewPassword.isBlank()) {
                                            Toast.makeText(
                                                context,
                                                "Please fill all fields",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                            return@Button
                                        }

                                        if (newPassword != confirmNewPassword) {
                                            Toast.makeText(
                                                context,
                                                "Passwords do not match",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                            return@Button
                                        }

                                        if (newPassword.length < 8) {
                                            Toast.makeText(
                                                context,
                                                "Password must be at least 8 characters",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                            return@Button
                                        }

                                        val hasPasswordProvider = user.providerData.any { it.providerId == "password" }
                                        if (!hasPasswordProvider) {
                                            Toast.makeText(
                                                context,
                                                "Password change are not allowed for this account provider",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                            return@Button
                                        }

                                        val credential = EmailAuthProvider.getCredential(currentEmail, oldPassword)
                                        user.reauthenticate(credential)
                                            .addOnSuccessListener {
                                                user.updatePassword(newPassword)
                                                    .addOnCompleteListener {
                                                        Toast.makeText(
                                                            context,
                                                            "Password updated",
                                                            Toast.LENGTH_SHORT
                                                        ).show()
                                                        oldPassword = ""
                                                        newPassword = ""
                                                        confirmNewPassword = ""
                                                        showChangePasswordModal = false
                                                    }
                                                    .addOnFailureListener {
                                                        Toast.makeText(
                                                            context,
                                                            "Unable to update password",
                                                            Toast.LENGTH_SHORT
                                                        ).show()
                                                    }
                                            }
                                            .addOnFailureListener {
                                                Toast.makeText(
                                                    context,
                                                    "Reauthentication failed",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(36.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
                                ) {
                                    Text("Confirm")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}