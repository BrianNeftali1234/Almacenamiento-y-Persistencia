package com.example.agendacontactosapp

import android.content.Context
import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ContactosActivity : AppCompatActivity() {

    private lateinit var listaContactos: List<Contacto>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_contactos)

        val tvSaludo = findViewById<TextView>(R.id.tvSaludo)
        val listView = findViewById<ListView>(R.id.listViewContactos)

        val prefs = getSharedPreferences("usuario_pref", Context.MODE_PRIVATE)
        val nombreUsuario = prefs.getString("nombre_usuario", "Usuario")
        tvSaludo.text = "Hola, $nombreUsuario"

        listaContactos = listOf(
            Contacto("Pio", "Amigo de la universidad", R.drawable.usuario1),
            Contacto("May", "Compañera de universidad", R.drawable.usuario2),
            Contacto("Carlos", "Familiar", R.drawable.usuario3)
        )

        val adaptador = ContactoAdapter(this, listaContactos)
        listView.adapter = adaptador

        listView.setOnItemClickListener { _, _, position, _ ->
            val contacto = listaContactos[position]
            Toast.makeText(this, "Llamando a: ${contacto.nombre}", Toast.LENGTH_SHORT).show()
        }
    }
}