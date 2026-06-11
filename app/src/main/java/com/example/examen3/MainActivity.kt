package com.example.examen3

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

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val dbHelper = DatabaseHelper(this)

        btnRegister.setOnClickListener {
            val usuario = etUsername.text.toString()
            if (usuario.isNotEmpty() && dbHelper.existeUsuario(usuario)) {
                Toast.makeText(this, "Ya está registrado", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, SignUpActivity::class.java)
                startActivity(intent)
            }
        }
    }
}