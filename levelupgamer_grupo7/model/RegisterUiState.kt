package com.example.levelupgamer_grupo7.model

// Esta clase contendrá los mensajes de error para cada campo.
// Son 'String?' porque pueden ser nulos (cuando no hay error).
data class RegisterErrors(
    val nameError: String? = null,
    val emailError: String? = null,
    val passError: String? = null
)

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val pass: String = "",
    // Añadimos el objeto de errores a nuestro estado principal
    val errors: RegisterErrors = RegisterErrors()
)