package com.example.agendacontactosapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombreUsuario)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarNombre)

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()

            if (nombre.isNotEmpty()) {
                val prefs = getSharedPreferences("usuario_pref", Context.MODE_PRIVATE)
                val editor = prefs.edit()
                editor.putString("nombre_usuario", nombre)
                editor.apply()

                val intent = Intent(this, ContactosActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Por favor ingresa tu nombre", Toast.LENGTH_SHORT).show()
            }
        }
    }
}