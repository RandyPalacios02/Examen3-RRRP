package com.example.examen3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val etSignUpUsername = findViewById<EditText>(R.id.etSignUpUsername)
        val etSignUpPassword = findViewById<EditText>(R.id.etSignUpPassword)
        val btnRegisterSubmit = findViewById<Button>(R.id.btnRegisterSubmit)
        val dbHelper = DatabaseHelper(this)

        btnRegisterSubmit.setOnClickListener {
            val usuario = etSignUpUsername.text.toString()
            val contrasenia = etSignUpPassword.text.toString()

            if (usuario.isEmpty() || contrasenia.isEmpty()) {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                // Guarda en la BD
                val insertado = dbHelper.registrarUsuario(usuario, contrasenia)
                if (insertado) {
                    Toast.makeText(this, "Registro creado en la BD", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}
