package com.ucas.advanceddevelopmentmidexam.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ucas.advanceddevelopmentmidexam.R
import com.ucas.advanceddevelopmentmidexam.ui.theme.AppBackground
import com.ucas.advanceddevelopmentmidexam.ui.theme.BorderColor
import com.ucas.advanceddevelopmentmidexam.ui.theme.LoginGreen
import com.ucas.advanceddevelopmentmidexam.ui.theme.MainText
import com.ucas.advanceddevelopmentmidexam.ui.theme.SecondaryText

@Composable
fun LoginScreen(
    onLogin: () -> Unit = {},
    onContact: () -> Unit = {}
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var passwordVisibility by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(26.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.app_logo),
                contentDescription = "App Logo",
                modifier = Modifier.size(32.dp)
            )

            Spacer(Modifier.width(6.dp))

            Text(
                text = "new App",
                color = LoginGreen,
                fontSize = 22.sp
            )
        }

        Spacer(Modifier.height(40.dp))

        Text(
            text = "Let's get started",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = MainText
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "Login to your Account",
            fontSize = 17.sp,
            color = SecondaryText
        )

        Spacer(Modifier.height(36.dp))

        Text(
            text =  "Email",
            color = MainText,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(36.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("abdo@gmail.com") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            keyboardOptions = KeyboardOptions( keyboardType = KeyboardType.Email ),
            colors = loginFieldColors()
        )

        Spacer(Modifier.height(18.dp))

        Text(
            text =  "Password",
            color = MainText,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(36.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("********") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            keyboardOptions = KeyboardOptions( keyboardType = KeyboardType.Password ),
            visualTransformation =
                if (passwordVisibility)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(
                    onClick = {
                        passwordVisibility = !passwordVisibility
                    }
                ) {
                    Icon(
                        painter = painterResource(
                            if (passwordVisibility)
                                R.drawable.ic_visibility
                            else
                                R.drawable.ic_visibility_off
                        ),
                        contentDescription = if (passwordVisibility)
                            "Hide password" else "Show password",
                        tint = MainText,
                        modifier = Modifier.size(24.dp)
                    )
                }
            },
            colors = loginFieldColors()
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "Forget Password?",
            color = LoginGreen,
            fontSize = 14.sp,
            modifier = Modifier.align(Alignment.End)
        )

        Spacer(Modifier.height(36.dp))

        Button(
            onClick = onLogin,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = LoginGreen,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Login",
                fontSize = 20.sp
            )
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Or login with account",
            color = SecondaryText,
            fontSize = 14.sp,
            modifier = Modifier.align(
                Alignment.CenterHorizontally
            )
        )

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SocialIcon(
                image = R.drawable.google,
                name = "Google",
                modifier = Modifier.weight(1f)
            )

            SocialIcon(
                image = R.drawable.apple,
                name = "Apple",
                modifier = Modifier.weight(1f)
            )

            SocialIcon(
                image = R.drawable.facebook,
                name = "Facebook",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(36.dp))

        Button(
            onClick = onContact,
            modifier = Modifier
                .width(150.dp)
                .height(46.dp)
                .align(Alignment.CenterHorizontally),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Contact",
                fontSize = 18.sp
            )
        }



    }

}

@Composable
private fun loginFieldColors() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = LoginGreen,
        unfocusedBorderColor = BorderColor,
        focusedTextColor = MainText,
        unfocusedTextColor = MainText,
        unfocusedPlaceholderColor = SecondaryText,
        focusedPlaceholderColor = SecondaryText,
        cursorColor = LoginGreen
    )

@Composable
fun SocialIcon(
    image: Int,
    name: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(46.dp)
            .border(
                width = 1.dp,
                color = BorderColor,
                shape = RoundedCornerShape(8.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = name,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}