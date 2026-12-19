package com.ucas.advanceddevelopmentmidexam.screens

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ucas.advanceddevelopmentmidexam.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(
    onBack: () -> Unit = {}
) {

    var fullName by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var address by rememberSaveable { mutableStateOf("") }

    val context = LocalContext.current

    Scaffold(
        containerColor = AppBackground,

        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 48.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Contact",
                            fontSize = 20.sp,
                            color = Color.White
                        )
                    }
                },

                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Text(
                            text = "←",
                            fontSize = 28.sp,
                            color = Color.White
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = ContactGreen
                )
            )
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {

            Box(
                modifier = Modifier.fillMaxWidth()
            ) {

                // Green Background
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(36.dp)
                        .background(ContactGreen)
                )

                // Contact Form Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                        .padding(top = 8.dp),

                    shape = RoundedCornerShape(6.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(14.dp)
                    ) {

                        Spacer(Modifier.height(12.dp))

                        Text(
                            text = "Contact Info",
                            color = ContactGreen,
                            fontSize = 19.sp
                        )

                        Spacer(Modifier.height(24.dp))

                        // Full Name
                        ContactField(
                            label = "Full Name",
                            placeholder = "Full Name",
                            value = fullName,
                            onValueChange = { fullName = it }
                        )

                        Spacer(Modifier.height(16.dp))

                        // Phone and Email
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {

                            ContactField(
                                label = "Phone",
                                placeholder = "966 XXXX XXXX",
                                value = phone,
                                onValueChange = { phone = it },
                                modifier = Modifier.weight(1f),
                                keyboardType = KeyboardType.Phone
                            )

                            ContactField(
                                label = "Email",
                                placeholder = "Email",
                                value = email,
                                onValueChange = { email = it },
                                modifier = Modifier.weight(1f),
                                keyboardType = KeyboardType.Email
                            )
                        }

                        Spacer(Modifier.height(16.dp))

                        // Address Details
                        ContactField(
                            label = "Address Details",
                            placeholder = "like Dubai, emara street,...",
                            value = address,
                            onValueChange = { address = it },
                            multiline = true
                        )

                        Spacer(Modifier.height(32.dp))

                        // Send Button
                        Button(
                            onClick = {
                                val message =
                                    if (
                                        fullName.isBlank() ||
                                        phone.isBlank() ||
                                        email.isBlank() ||
                                        address.isBlank()
                                    ) {
                                        "Please complete all fields"
                                    } else {
                                        "Contact information completed"
                                    }

                                Toast.makeText(
                                    context,
                                    message,
                                    Toast.LENGTH_SHORT
                                ).show()
                            },

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp),

                            shape = RoundedCornerShape(50.dp),

                            colors = ButtonDefaults.buttonColors(
                                containerColor = ContactGreen,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = "Send",
                                fontSize = 18.sp
                            )
                        }

                        Spacer(Modifier.height(32.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun ContactField(
    label: String,
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    multiline: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text
) {

    Column(modifier = modifier) {

        Text(
            text = label,
            fontSize = 14.sp,
            color = MainText
        )

        Spacer(Modifier.height(6.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,

            placeholder = {
                Text(
                    text = placeholder,
                    fontSize = 13.sp,
                    color = Color.LightGray
                )
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(
                    if (multiline) 150.dp else 56.dp
                ),

            singleLine = !multiline,

            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType
            ),

            shape = RoundedCornerShape(4.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ContactGreen,
                unfocusedBorderColor = BorderColor,
                focusedTextColor = MainText,
                unfocusedTextColor = MainText,
                cursorColor = ContactGreen
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ContactScreenPreview() {
    ContactScreen()
}