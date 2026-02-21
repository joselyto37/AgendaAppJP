package com.example.agendaappjp

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "AgendaDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL(
            "CREATE TABLE usuarios(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "usuario TEXT UNIQUE," +
                    "password TEXT)"
        )

        db.execSQL(
            "CREATE TABLE contactos(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nombre TEXT," +
                    "telefono TEXT," +
                    "email TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS usuarios")
        db.execSQL("DROP TABLE IF EXISTS contactos")
        onCreate(db)
    }

    // ------------------ USUARIOS ------------------

    fun registrarUsuario(usuario: String, password: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("usuario", usuario)
        values.put("password", password)

        val resultado = db.insert("usuarios", null, values)
        return resultado != -1L
    }

    fun validarUsuario(usuario: String, password: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM usuarios WHERE usuario=? AND password=?",
            arrayOf(usuario, password)
        )

        val existe = cursor.count > 0
        cursor.close()
        return existe
    }

    // ------------------ CONTACTOS ------------------

    fun insertarContacto(nombre: String, telefono: String, email: String) {
        val db = writableDatabase
        val values = ContentValues()
        values.put("nombre", nombre)
        values.put("telefono", telefono)
        values.put("email", email)
        db.insert("contactos", null, values)
    }

    fun obtenerContactos(): List<String> {
        val lista = ArrayList<String>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM contactos", null)

        if (cursor.moveToFirst()) {
            do {
                val nombre = cursor.getString(1)
                val telefono = cursor.getString(2)
                val email = cursor.getString(3)
                lista.add("$nombre - $telefono - $email")
            } while (cursor.moveToNext())
        }

        cursor.close()
        return lista
    }

    fun eliminarContacto(nombre: String) {
        val db = writableDatabase
        db.delete("contactos", "nombre=?", arrayOf(nombre))
    }

    fun buscarContacto(texto: String): List<String> {
        val lista = ArrayList<String>()
        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM contactos WHERE nombre LIKE ?",
            arrayOf("%$texto%")
        )

        if (cursor.moveToFirst()) {
            do {
                val nombre = cursor.getString(1)
                val telefono = cursor.getString(2)
                val email = cursor.getString(3)
                lista.add("$nombre - $telefono - $email")
            } while (cursor.moveToNext())
        }

        cursor.close()
        return lista
    }

    fun actualizarContacto(
        nombreOriginal: String,
        nombreNuevo: String,
        telefono: String,
        email: String
    ) {
        val db = writableDatabase
        val values = ContentValues()
        values.put("nombre", nombreNuevo)
        values.put("telefono", telefono)
        values.put("email", email)

        db.update("contactos", values, "nombre=?", arrayOf(nombreOriginal))
    }
}