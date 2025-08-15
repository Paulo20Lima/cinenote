package br.com.github.paulo20lima.cinenote

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class TituloAdapter(
    private val onClick: (Titulo) -> Unit,
    private val onDelete: (Titulo) -> Unit
) : ListAdapter<Titulo, TituloAdapter.VH>(Diff()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_titulo, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }

    inner class VH(item: View) : RecyclerView.ViewHolder(item) {
        private val txtTitulo: TextView = item.findViewById(R.id.textTitulo)
        private val rating: RatingBar = item.findViewById(R.id.ratingBar)
        private val btnDelete: ImageView = item.findViewById(R.id.btnDelete)

        fun bind(t: Titulo) {
            txtTitulo.text = t.titulo
            rating.rating = t.nota.toFloat()
            itemView.setOnClickListener { onClick(t) }
            btnDelete.setOnClickListener { onDelete(t) }
        }
    }

    class Diff : DiffUtil.ItemCallback<Titulo>() {
        override fun areItemsTheSame(a: Titulo, b: Titulo) = a.id == b.id
        override fun areContentsTheSame(a: Titulo, b: Titulo) = a == b
    }
}
