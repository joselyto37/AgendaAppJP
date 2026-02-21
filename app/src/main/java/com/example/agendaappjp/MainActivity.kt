package com.example.agendaappjp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)

        val etUser = findViewById<EditText>(R.id.etUser)
        val etPass = findViewById<EditText>(R.id.etPass)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        // REGISTRAR USUARIO
        btnRegister.setOnClickListener {

            val usuario = etUser.text.toString().trim()
            val password = etPass.text.toString().trim()

            if (usuario.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Complete los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val registrado = db.registrarUsuario(usuario, password)

            if (registrado) {
                Toast.makeText(this, "Usuario registrado", Toast.LENGTH_SHORT).show()
                etUser.text.clear()
                etPass.text.clear()
            } else {
                Toast.makeText(this, "Usuario ya existe", Toast.LENGTH_SHORT).show()
            }
        }

        // LOGIN
        btnLogin.setOnClickListener {

            val usuario = etUser.text.toString().trim()
            val password = etPass.text.toString().trim()

            if (usuario.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Complete los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val valido = db.validarUsuario(usuario, password)

            if (valido) {

                Toast.makeText(this, "Login correcto", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, ContactosActivity::class.java)
                startActivity(intent)

                finish()

            } else {
                Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
            }
        }
    }
}