package com.example.levelupgamer_grupo7.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect // Importamos LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController // Importamos NavController
import androidx.navigation.compose.rememberNavController // Importamos NavController para el Preview
import com.example.levelupgamer_grupo7.ui.theme.LevelUpGamer_Grupo7Theme
import com.example.levelupgamer_grupo7.viewmodel.RegisterViewModel

// Se añade el navController como parámetro obligatorio
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    navController: NavController,
    viewModel: RegisterViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    // 1. Escuchamos
    val navigateToProfile by viewModel.navigateToProfile.collectAsState()

    // 2. Usamos LaunchedEffect para manejar efectos secundarios (navegación)
    // El efecto se ejecuta cada vez que 'navigateToProfile' cambie a true.
    LaunchedEffect(navigateToProfile) {
        if (navigateToProfile) {
            println("Navegando a la pantalla de Perfil")
            viewModel.onNavigationDone() // 3. Reseteamos el estado para evitar re-navegaciones
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Crear Cuenta en Level-Up Gamer",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        OutlinedTextField(
            value = uiState.name,
            onValueChange = { viewModel.onNameChange(it) },
            label = { Text("Nombre Completo") },
            modifier = Modifier.fillMaxWidth(),
            isError = uiState.errors.nameError != null,
            supportingText = {
                uiState.errors.nameError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = uiState.email,
            onValueChange = { viewModel.onEmailChange(it) },
            label = { Text("Correo Electrónico") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
            isError = uiState.errors.emailError != null,
            supportingText = {
                uiState.errors.emailError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = uiState.pass,
            onValueChange = { viewModel.onPassChange(it) },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth(),
            isError = uiState.errors.passError != null,
            supportingText = {
                uiState.errors.passError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = { viewModel.onRegisterClicked() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("REGISTRARSE")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    LevelUpGamer_Grupo7Theme {
        // Necesitas pasar un NavController de prueba al Preview
        RegisterScreen(navController = rememberNavController())
    }
}
