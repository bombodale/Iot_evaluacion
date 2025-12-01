package com.example.evaluacion_iot

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CreateNewsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_news)

        val btnVolver = findViewById<Button>(R.id.btnVolver)
        val btnCrear = findViewById<Button>(R.id.btnCrearNoticia)

        // Acción del botón Volver
        btnVolver.setOnClickListener {
            finish() // Cierra la actividad y vuelve a la anterior
        }

        // Acción del botón Crear Noticia
        btnCrear.setOnClickListener {
            // Aquí iría la lógica para guardar los datos (título, bajada, url, cuerpo)
            Toast.makeText(this, "Noticia publicada con éxito", Toast.LENGTH_SHORT).show()
            finish() // Cierra la actividad y vuelve al Home
        }
    }
}