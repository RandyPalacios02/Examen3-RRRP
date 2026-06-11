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
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val dbHelper = DatabaseHelper(this)

        // BOTÓN INICIAR SESIÓN (Punto 6)
        btnLogin.setOnClickListener {
            val usuario = etUsername.text.toString()
            val contrasenia = etPassword.text.toString()

            if (dbHelper.validarUsuario(usuario, contrasenia)) {
                val intent = Intent(this, ProfileActivity::class.java)
                // Le pasamos el nombre del usuario a la pantalla de Perfil
                intent.putExtra("USUARIO_LOGUEADO", usuario)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Las credenciales no son correctas", Toast.LENGTH_SHORT).show()
            }
        }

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