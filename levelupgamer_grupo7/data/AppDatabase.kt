package com.example.levelupgamer_grupo7.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.levelupgamer_grupo7.model.User

@Database(entities = [User::class], version = 1) // Le decimos qué tablas tiene y la versión
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao // La base de datos nos proveerá una instancia del DAO

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "levelup_gamer_db" // Nombre de nuestro archivo de base de datos
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}