package com.example.copadomundo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class MainActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewJogos)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = JogoAdapter(getJogos())
    }

    private fun getJogos(): List<Jogo> {
        return listOf(
            Jogo("Brasil", "Sérvia", "24/11/2022", "16:00", "Lusail"),
            Jogo("Brasil", "Suíça", "28/11/2022", "13:00", "Stadium 974"),
            Jogo("Camarões", "Brasil", "02/12/2022", "16:00", "Lusail")
        )
    }
}

