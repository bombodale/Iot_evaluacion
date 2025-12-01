package com.example.evaluacion_iot

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val loginButton = findViewById<Button>(R.id.logg)
        val registerButton = findViewById<Button>(R.id.button2)



        loginButton.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Aviso")
                .setMessage("Redirigiendo a la pantalla de login...")
                .setPositiveButton("OK") { dialog, _ ->
                    dialog.dismiss()
                    val intent = Intent(this, MainActivity2::class.java)
                    startActivity(intent)
                }
                .show()
        }

        registerButton.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Aviso")
                .setMessage("Redirigiendo a la pantalla de registro...")
                .setPositiveButton("OK") { dialog, _ ->

                    dialog.dismiss()
                    val intent = Intent(this, Nuevo_user::class.java)
                    startActivity(intent)
                }
                .show()
        }
    }
}