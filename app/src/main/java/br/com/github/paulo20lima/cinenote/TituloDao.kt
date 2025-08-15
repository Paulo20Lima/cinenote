package br.com.github.paulo20lima.cinenote

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TituloDao {

    @Query("SELECT * FROM titulos ORDER BY id DESC")
    fun getTodos(): Flow<List<Titulo>>

    @Insert
    suspend fun insert(titulo: Titulo)

    @Update
    suspend fun update(titulo: Titulo)

    @Delete
    suspend fun delete(titulo: Titulo)

    @Query("SELECT * FROM titulos WHERE id = :id")
    suspend fun getById(id: Int): Titulo?
}
