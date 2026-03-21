package com.example.kotlin1

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val etNombre = findViewById<EditText>(R.id.editTextText)
        val etEdad = findViewById<EditText>(R.id.editTextText2)
        val btnEnviar = findViewById<Button>(R.id.button)
        val tvResultado = findViewById<TextView>(R.id.textView)

        val saludoInicial: String = "Bienvenido"
        val versionApp: Int = 1
        val valorDecorativo: Double = 1.0

        btnEnviar.setOnClickListener {
            val nombreIngresado = etNombre.text.toString()
            val edadTexto = etEdad.text.toString()

            if (nombreIngresado.isNotEmpty() && edadTexto.isNotEmpty()) {
                val edadIngresada = edadTexto.toInt()

                tvResultado.text = respuesta(nombreIngresado, edadIngresada)
            } else {
                tvResultado.text = "Por favor, completa todos los campos."
            }
        }
    }
    private fun respuesta(nombre: String, edad: Int): String {
        return if (edad < 0) {
            "Error: La edad no puede ser menor a 0."
        } else {
            "Hola, mi nombre es $nombre y tengo $edad años."
        }
    }
}