package br.com.github.paulo20lima.cinenote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class TituloViewModelFactory(private val repo: TituloRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(c: Class<T>): T {
        if (c.isAssignableFrom(TituloViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TituloViewModel(repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
