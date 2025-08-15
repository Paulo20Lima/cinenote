package br.com.github.paulo20lima.cinenote

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "titulos")
data class Titulo(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val nota: Int,
    val comentario: String
)
