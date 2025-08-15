package br.com.github.paulo20lima.cinenote

import androidx.lifecycle.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.map

class TituloViewModel(private val repository: TituloRepository) : ViewModel() {

    private val buscaQuery = MutableLiveData("")

    val titulosFiltrados: LiveData<List<Titulo>> = buscaQuery.switchMap { query ->
        repository.todos().map { lista ->
            if (query.isBlank()) lista
            else lista.filter { it.titulo.contains(query, ignoreCase = true) }
        }.asLiveData()
    }

    fun setBuscaQuery(q: String) {
        buscaQuery.value = q
    }

    fun salvar(titulo: Titulo) = viewModelScope.launch {
        if (titulo.id == 0) repository.inserir(titulo)
        else repository.atualizar(titulo)
    }

    fun deletar(titulo: Titulo) = viewModelScope.launch {
        repository.deletar(titulo)
    }

    fun recarregar() {
        buscaQuery.value = buscaQuery.value
    }
}
