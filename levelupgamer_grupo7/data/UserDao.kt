package com.example.levelupgamer_grupo7.data

import androidx.room.Dao
import androidx.room.Insert
import com.example.levelupgamer_grupo7.model.User

@Dao
interface UserDao {
    @Insert
    suspend fun insertUser(user: User)

    // TODO: Más adelante podemos añadir funciones para obtener usuarios, borrarlos, etc.
}