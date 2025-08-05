package com.example.copadomundo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class JogoAdapter(private val jogos: List<Jogo>) :
    RecyclerView.Adapter<JogoAdapter.JogoViewHolder>() {

    class JogoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textoSelecoes: TextView = itemView.findViewById(R.id.textoSelecoes)
        val textoDataHora: TextView = itemView.findViewById(R.id.textoDataHora)
        val textoLocal: TextView = itemView.findViewById(R.id.textoLocal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JogoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_jogo, parent, false)
        return JogoViewHolder(view)
    }

    override fun onBindViewHolder(holder: JogoViewHolder, position: Int) {
        val jogo = jogos[position]
        holder.textoSelecoes.text = "\${jogo.selecaoCasa} x \${jogo.selecaoVisitante}"
        holder.textoDataHora.text = "\${jogo.data} às \${jogo.hora}"
        holder.textoLocal.text = jogo.local
    }

    override fun getItemCount() = jogos.size
}
