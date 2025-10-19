package com.example.levelupgamer_grupo7.ui.theme.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.levelupgamer_grupo7.ui.theme.LevelUpGamer_Grupo7Theme

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Mi Perfil",
            style = MaterialTheme.typography.headlineMedium
        )
        // TODO: Aquí mostraremos la información real del usuario
        Text(text = "Nombre: Usuario de Prueba")
        Text(text = "Correo: test@levelup.com")
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    LevelUpGamer_Grupo7Theme {
        ProfileScreen()
    }
}