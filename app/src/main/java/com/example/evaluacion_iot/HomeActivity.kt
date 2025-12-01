package com.example.evaluacion_iot

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Configuración del RecyclerView (Lista de noticias)
        // Por ahora estará vacía hasta que implementemos el adaptador y los datos
        val rvNoticias = findViewById<RecyclerView>(R.id.rvNoticias)
        rvNoticias.layoutManager = LinearLayoutManager(this)

        // Botón flotante para agregar noticia
        val fabAgregar = findViewById<FloatingActionButton>(R.id.fabAgregarNoticia)
        fabAgregar.setOnClickListener {
            val intent = Intent(this, CreateNewsActivity::class.java)
            startActivity(intent)
        }
    }
}