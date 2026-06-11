package com.example.examen3

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        val tvPlayerLabel = findViewById<TextView>(R.id.tvPlayerLabel)
        val tvLastConnection = findViewById<TextView>(R.id.tvLastConnection)
        val usuario = intent.getStringExtra("USUARIO_LOGUEADO") ?: "Jugador"
        tvPlayerLabel.text = usuario
        val sharedPref = getSharedPreferences("AppPrefs", MODE_PRIVATE)
        val llaveConexion = "ultima_conexion_$usuario"
        val ultimaConexion = sharedPref.getString(llaveConexion, "Primera conexión")
        tvLastConnection.text = "Ultima conexión: $ultimaConexion"
        val formatoFecha = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
        val fechaActual = formatoFecha.format(Date())
        sharedPref.edit().putString(llaveConexion, fechaActual).apply()
    }
}