package com.example.levelupgamer_grupo7.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users") // Le decimos a Room que esta clase es una tabla llamada "users"
data class User(
    @PrimaryKey(autoGenerate = true) // Cada usuario tendrá un ID único que se genera automáticamente
    val id: Int = 0,
    val name: String,
    val email: String,
    val pass: String
)