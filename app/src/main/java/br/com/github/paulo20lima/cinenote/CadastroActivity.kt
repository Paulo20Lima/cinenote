package br.com.github.paulo20lima.cinenote

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import br.com.github.paulo20lima.cinenote.databinding.ActivityCadastroBinding

class CadastroActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_ID = "titulo_id"
        const val EXTRA_TITULO = "titulo_nome"
        const val EXTRA_NOTA = "titulo_nota"
        const val EXTRA_COMENTARIO = "titulo_comentario"
    }
    private lateinit var binding: ActivityCadastroBinding
    private val vm by viewModels<TituloViewModel> {
        TituloViewModelFactory(
            TituloRepository(AppDatabase.getInstance(this).tituloDao())
        )
    }

    override fun onCreate(s: Bundle?) {
        super.onCreate(s)
        binding = ActivityCadastroBinding.inflate(layoutInflater); setContentView(binding.root)

        val id = intent.getIntExtra(EXTRA_ID, 0)
        if (id != 0) {
            binding.editTitulo.setText(intent.getStringExtra(EXTRA_TITULO))
            binding.ratingNota.rating = intent.getIntExtra(EXTRA_NOTA, 0).toFloat()
            binding.editComentario.setText(intent.getStringExtra(EXTRA_COMENTARIO))
        }

        binding.btnSalvar.setOnClickListener {
            val t = binding.editTitulo.text?.toString()?.trim()
            if (t.isNullOrBlank()) {
                Toast.makeText(this, "Preencha o título", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val novo = Titulo(
                id = id,
                titulo = t,
                nota = binding.ratingNota.rating.toInt(),
                comentario = binding.editComentario.text?.toString()?.trim() ?: ""
            )
            vm.salvar(novo)
            Toast.makeText(this, "Salvo!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
