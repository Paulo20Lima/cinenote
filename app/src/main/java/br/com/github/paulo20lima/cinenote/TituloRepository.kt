package br.com.github.paulo20lima.cinenote

import kotlinx.coroutines.flow.Flow

class TituloRepository(private val dao: TituloDao) {

    fun todos(): Flow<List<Titulo>> = dao.getTodos()

    suspend fun inserir(titulo: Titulo) = dao.insert(titulo)

    suspend fun atualizar(titulo: Titulo) = dao.update(titulo)

    suspend fun deletar(titulo: Titulo) = dao.delete(titulo)

    suspend fun getPorId(id: Int): Titulo? = dao.getById(id)
}
