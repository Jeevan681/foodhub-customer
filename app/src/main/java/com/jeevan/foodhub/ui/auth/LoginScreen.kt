package com.jeevan.foodhub.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.jeevan.foodhub.navigation.Screen
import com.jeevan.foodhub.ui.components.PrimaryButton
import com.jeevan.foodhub.ui.components.PrimaryTextField
import com.jeevan.foodhub.utils.AppContainer
import com.jeevan.foodhub.viewmodel.AuthViewModel
import com.jeevan.foodhub.viewmodel.AuthViewModelFactory

@Composable
fun LoginScreen(
    navController: NavController
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val context = LocalContext.current

    val authViewModel: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(
            AppContainer.provideAuthRepository(context)
        )
    )
    val loading by authViewModel.loading.collectAsState()

    val message by authViewModel.message.collectAsState()

    val loginSuccess by authViewModel.loginSuccess.collectAsState()
    LaunchedEffect(loginSuccess) {

        if (loginSuccess) {

            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Login.route) {
                    inclusive = true
                }
            }

        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {

        Text(
            text = "🍔",
            fontSize = 64.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "FoodHub",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Welcome Back"
        )

        Spacer(modifier = Modifier.height(40.dp))

        PrimaryTextField(
            value = email,
            onValueChange = {
                email = it
            },
            label = "Email"
        )

        Spacer(modifier = Modifier.height(16.dp))

        PrimaryTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = "Password",
            isPassword = true
        )

        Spacer(modifier = Modifier.height(12.dp))
        if (message.isNotEmpty()) {

            Text(
                text = message,
                color =
                    if (loginSuccess)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.error
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
        PrimaryButton(

            text = "Login",

            loading = loading,

            onClick = {
                authViewModel.login(
                    email,
                    password
                )
            }

        )

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(

            onClick = {

                navController.navigate(Screen.Register.route)

            }

        ) {

            Text("Create Account")

        }

    }

}