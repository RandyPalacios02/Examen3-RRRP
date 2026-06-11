package com.example.examen3

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "Examen3DB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        // Creamos la tabla de usuarios con su contraseña
        db.execSQL("CREATE TABLE Usuarios (usuario TEXT PRIMARY KEY, password TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}

    // Método para el Paso 4: Guardar usuario
    fun registrarUsuario(usuario: String, contrasenia: String): Boolean {
        val db = this.writableDatabase
        val valores = ContentValues().apply {
            put("usuario", usuario)
            put("password", contrasenia)
        }
        val resultado = db.insert("Usuarios", null, valores)
        return resultado != -1L
    }

    // Método para el Paso 8: Verificar si ya existe
    fun existeUsuario(usuario: String): Boolean {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM Usuarios WHERE usuario = ?", arrayOf(usuario))
        val existe = cursor.count > 0
        cursor.close()
        return existe
    }

    // Método que usaremos más adelante para el Paso 6 (Login)
    fun validarUsuario(usuario: String, contrasenia: String): Boolean {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM Usuarios WHERE usuario = ? AND password = ?", arrayOf(usuario, contrasenia))
        val valido = cursor.count > 0
        cursor.close()
        return valido
    }
}