package com.example.appbelajar.ui.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import com.example.appbelajar.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.appbelajar.core.AppRoutes

@Composable
fun Register(navController: NavController) {
    val gray = Color(0xFF555555)
    var name by remember {mutableStateOf("")}
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var verifyPass by remember { mutableStateOf( "") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current

    Scaffold { paddingValue ->
        Box(
            modifier = Modifier
                .padding(paddingValue)
                .padding(24.dp),
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(space = 24.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.Start,
                modifier = Modifier
                    .fillMaxSize()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                ) {
                    Text(
                        text = "Register",
                        style = TextStyle(
                            fontSize = 24.sp,
                            fontWeight = FontWeight(600),
                        )
                    )
                    Text(
                        modifier = Modifier
                            .padding(top = 8.dp),
                        text = "Don't have an account yet? Create one now!",
                    )
                }

                Column(
                ) {
                    Text(
                        text = "Name"
                    )

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        placeholder = { Text("Enter your name") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = gray,
                            unfocusedBorderColor = gray,
                            cursorColor = gray
                        ),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                    )

                    Spacer(modifier = Modifier
                        .height(16.dp))
                    Text(
                        text = "Email Address"
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("Enter your email address") },
                        modifier = Modifier
                            .fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = gray,
                            unfocusedBorderColor = gray,
                            cursorColor = gray
                        ),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                    )

                    Spacer(modifier = Modifier
                        .height(16.dp))
                    Text(
                        text = "Password"
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("Enter your password") },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            val image = if (passwordVisible)
                                R.drawable.rounded_visibility_24
                            else
                                R.drawable.rounded_visibility_off_24

                            val description = if (passwordVisible) "Hide password" else "Show password"

                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    painter = painterResource(id = image),
                                    contentDescription = description
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth()

                    )

                    Spacer(modifier = Modifier
                        .height(16.dp))
                    Text(
                        text = "Verify Password"
                    )

                    OutlinedTextField(
                        value = verifyPass,
                        onValueChange = { verifyPass = it },
                        placeholder = { Text("Enter your password again") },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            val image = if (passwordVisible)
                                R.drawable.rounded_visibility_24
                            else
                                R.drawable.rounded_visibility_off_24

                            val description = if (passwordVisible) "Hide password" else "Show password"

                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    painter = painterResource(id = image),
                                    contentDescription = description
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth()

                    )

                    Spacer(modifier = Modifier
                        .height(16.dp)
                    )

                    Button(

                        onClick = {
                            if (password == verifyPass){
                                if (password.isNotEmpty()){
                                    navController.navigate(AppRoutes.Login.routes)
                                } else {
                                    errorMessage = "Password tidak boleh kosong"
                                    Toast.makeText(
                                        context,
                                        "Password tidak boleh kosong",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            } else {
                                errorMessage = "Password dan konfirmasi tidak cocok"
                                Toast.makeText(
                                    context,
                                    "Password dan konfirmasi tidak cocok",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2B7FFF)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .fillMaxWidth()
                    ) {
                        Text("Register")
                    }

                    Spacer(modifier = Modifier
                        .height(16.dp)
                    )

                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                    ){
                        Text(
                            text = "Already have an account?"
                        )
                        Spacer(modifier = Modifier
                            .width(4.dp)
                        )
                        Text(
                            text = "Login Now!",
                            style = TextStyle(
                                fontWeight = FontWeight(600)
                            ),
                            modifier = Modifier
                                .clickable(onClick = { navController.navigate(AppRoutes.Login.routes) })

                        )
                    }
                }
            }

        }
    }
}

@Preview
@Composable
fun RegisterPreview() {
    Register(navController = rememberNavController())
}