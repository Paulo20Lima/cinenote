package br.com.github.paulo20lima.cinenote

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import br.com.github.paulo20lima.cinenote.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: TituloViewModel
    private lateinit var adapter: TituloAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = AppDatabase.getInstance(applicationContext)
        val repository = TituloRepository(db.tituloDao())
        val factory = TituloViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[TituloViewModel::class.java]

        adapter = TituloAdapter(
            onClick = { titulo ->
                val intent = Intent(this, CadastroActivity::class.java).apply {
                    putExtra(CadastroActivity.EXTRA_ID, titulo.id)
                    putExtra(CadastroActivity.EXTRA_TITULO, titulo.titulo)
                    putExtra(CadastroActivity.EXTRA_NOTA, titulo.nota)
                    putExtra(CadastroActivity.EXTRA_COMENTARIO, titulo.comentario)
                }
                startActivity(intent)
            },
            onDelete = { titulo ->
                viewModel.deletar(titulo)
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        viewModel.titulosFiltrados.observe(this) { lista ->
            adapter.submitList(lista)
        }

        binding.searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false
            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.setBuscaQuery(newText ?: "")
                return true
            }
        })

        binding.fabAdicionar.setOnClickListener {
            startActivity(Intent(this, CadastroActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.recarregar()
    }
}
