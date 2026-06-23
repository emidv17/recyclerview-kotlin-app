package com.example.recyclerviewapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lista = listOf(
            Item("Elemento 1", "Descripción del elemento 1", R.mipmap.ic_launcher),
            Item("Elemento 2", "Descripción del elemento 2", R.mipmap.ic_launcher),
            Item("Elemento 3", "Descripción del elemento 3", R.mipmap.ic_launcher),
            Item("Elemento 4", "Descripción del elemento 4", R.mipmap.ic_launcher),
            Item("Elemento 5", "Descripción del elemento 5", R.mipmap.ic_launcher),
            Item("Elemento 6", "Descripción del elemento 6", R.mipmap.ic_launcher),
            Item("Elemento 7", "Descripción del elemento 7", R.mipmap.ic_launcher),
            Item("Elemento 8", "Descripción del elemento 8", R.mipmap.ic_launcher),
            Item("Elemento 9", "Descripción del elemento 9", R.mipmap.ic_launcher),
            Item("Elemento 10", "Descripción del elemento 10", R.mipmap.ic_launcher),
            Item("Elemento 11", "Descripción del elemento 11", R.mipmap.ic_launcher),
            Item("Elemento 12", "Descripción del elemento 12", R.mipmap.ic_launcher),
            Item("Elemento 13", "Descripción del elemento 13", R.mipmap.ic_launcher),
            Item("Elemento 14", "Descripción del elemento 14", R.mipmap.ic_launcher),
            Item("Elemento 15", "Descripción del elemento 15", R.mipmap.ic_launcher)
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ItemAdapter(lista)
    }
}