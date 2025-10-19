package com.example.levelupgamer_grupo7.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.levelupgamer_grupo7.data.AppDatabase
import com.example.levelupgamer_grupo7.model.RegisterErrors
import com.example.levelupgamer_grupo7.model.RegisterUiState
import com.example.levelupgamer_grupo7.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// El ViewModel extiende de AndroidViewModel para acceder al contexto de la aplicación,
// necesario para inicializar la base de datos (Room).
class RegisterViewModel(application: Application) : AndroidViewModel(application) {
    private val userDao = AppDatabase.getInstance(application).userDao()
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()
    private val _navigateToProfile = MutableStateFlow(false)
    val navigateToProfile: StateFlow<Boolean> = _navigateToProfile.asStateFlow()
    fun onNameChange(name: String) {
        _uiState.update { currentState ->
            currentState.copy(name = name, errors = currentState.errors.copy(nameError = null))
        }
    }

    fun onEmailChange(email: String) {
        _uiState.update { currentState ->
            currentState.copy(email = email, errors = currentState.errors.copy(emailError = null))
        }
    }

    fun onPassChange(pass: String) {
        _uiState.update { currentState ->
            currentState.copy(pass = pass, errors = currentState.errors.copy(passError = null))
        }
    }

    fun onRegisterClicked() {
        if (validateForm()) {
            viewModelScope.launch {
                // 7. Lógica para crear y guardar el User
                val newUser = User(
                    name = uiState.value.name,
                    email = uiState.value.email,
                    pass = uiState.value.pass
                )
                // Usamos el DAO para insertar el usuario
                userDao.insertUser(newUser)

                println("¡Validación exitosa! Usuario guardado: $newUser")

                // ¡Avisamos a la UI que debe navegar!
                _navigateToProfile.value = true
            }
        }
    }

    // Función para resetear el estado de navegación después de que la UI lo haya consumido
    fun onNavigationDone() {
        _navigateToProfile.value = false
    }

    private fun validateForm(): Boolean {
        val currentState = _uiState.value
        // Validación básica de campos no vacíos/longitud mínima/formato de email
        val nameError = if (currentState.name.isBlank()) "El nombre no puede estar vacío" else null
        val emailError = if (!android.util.Patterns.EMAIL_ADDRESS.matcher(currentState.email).matches()) "Correo electrónico inválido" else null
        val passError = if (currentState.pass.length < 6) "La contraseña debe tener al menos 6 caracteres" else null

        val newErrors = RegisterErrors(
            nameError = nameError,
            emailError = emailError,
            passError = passError
        )
        _uiState.update { it.copy(errors = newErrors) }
        return nameError == null && emailError == null && passError == null
    }
}
