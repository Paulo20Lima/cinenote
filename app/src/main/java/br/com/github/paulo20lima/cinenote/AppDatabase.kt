package br.com.github.paulo20lima.cinenote

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Titulo::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tituloDao(): TituloDao

    companion object {
        @Volatile private var INST: AppDatabase? = null
        fun getInstance(ct: Context): AppDatabase = INST ?: synchronized(this) {
            Room.databaseBuilder(ct.applicationContext, AppDatabase::class.java, "cinenote.db")
                .fallbackToDestructiveMigration().build().also { INST = it }
        }
    }
}
