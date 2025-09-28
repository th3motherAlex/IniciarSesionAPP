package com.example.authui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import com.example.authui.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { App() }
    }
}

@Serializable object LoginRoute
@Serializable object RegisterRoute

@Composable
fun App() {
    val nav = rememberNavController()
    AppTheme {
        NavHost(navController = nav, startDestination = LoginRoute) {
            composable<LoginRoute> {
                LoginScreen(
                    onLogin = { _, _ -> /* TODO */ },
                    onClickSignUp = { nav.navigate(RegisterRoute) }
                )
            }
            composable<RegisterRoute> {
                RegisterScreen(
                    onRegister = { _, _, _, _ -> /* TODO */ },
                    onBack = { nav.popBackStack() }
                )
            }
        }
    }
}



@Composable
fun LoginScreen(
    onLogin: (email: String, password: String) -> Unit,
    onClickSignUp: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    AuthScaffold(
        title = "Iniciar Sesion",
        bottomHint = {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("¿No tienes una cuenta? ")
                Text(
                    "Regístrate",
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable { onClickSignUp() }
                )
            }
        }
    ) {
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
        )

        Spacer(Modifier.height(12.dp))


        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { onLogin(email, pass) },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Iniciar Sesion") }
    }
}



@Composable
fun RegisterScreen(
    onRegister: (first: String, last: String, email: String, pass: String) -> Unit,
    onBack: () -> Unit
) {
    var first by remember { mutableStateOf("") }
    var last by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }

    AuthScaffold(
        title = "Registrate",
        showBack = true,
        onBack = onBack,
        bottomHint = {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("¿Ya tienes cuenta? ")
                Text(
                    "Inicia sesión",
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable { onBack() }
                )
            }
        }
    ) {
        OutlinedTextField(
            value = first,
            onValueChange = { first = it },
            label = { Text("Primer nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = last,
            onValueChange = { last = it },
            label = { Text("Apellidos") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = confirm,
            onValueChange = { confirm = it },
            label = { Text("Confirma Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = { onRegister(first, last, email, pass) },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
            enabled = pass.isNotBlank() && pass == confirm
        ) { Text("Inicia Sesion") }
    }
}

@Composable
private fun AuthScaffold(
    title: String,
    showBack: Boolean = false,
    onBack: () -> Unit = {},
    bottomHint: @Composable () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(Modifier.fillMaxSize()) {
            Card(
                shape = RoundedCornerShape(28.dp),
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(24.dp)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp, vertical = 24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (showBack) {
                            Text(
                                "<",
                                style = MaterialTheme.typography.titleLarge,
                                modifier = Modifier
                                    .clickable { onBack() }
                                    .padding(end = 8.dp)
                            )
                        }
                        Text(
                            title,
                            style = MaterialTheme.typography.headlineMedium,
                            textAlign = TextAlign.Start
                        )
                    }

                    Spacer(Modifier.height(24.dp))
                    content()

                    Spacer(Modifier.height(24.dp))
                    bottomHint()
                }
            }
        }
    }
}
