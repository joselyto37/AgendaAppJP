package com.example.agendaappjp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AgregarContactoActivity : AppCompatActivity() {

    lateinit var db: DatabaseHelper
    lateinit var etNombre: EditText
    lateinit var etTelefono: EditText
    lateinit var etEmail: EditText
    lateinit var btnGuardar: Button

    var nombreOriginal: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_contacto)

        db = DatabaseHelper(this)

        etNombre = findViewById(R.id.etNombre)
        etTelefono = findViewById(R.id.etTelefono)
        etEmail = findViewById(R.id.etEmail)
        btnGuardar = findViewById(R.id.btnGuardar)

        // SI VIENE PARA EDITAR
        nombreOriginal = intent.getStringExtra("nombre")

        if (nombreOriginal != null) {
            etNombre.setText(nombreOriginal)
            etTelefono.setText(intent.getStringExtra("telefono"))
            etEmail.setText(intent.getStringExtra("email"))
            btnGuardar.text = "Actualizar"
        }

        btnGuardar.setOnClickListener {

            val nombre = etNombre.text.toString()
            val telefono = etTelefono.text.toString()
            val email = etEmail.text.toString()

            if (nombreOriginal == null) {
                db.insertarContacto(nombre, telefono, email)
                Toast.makeText(this, "Contacto agregado", Toast.LENGTH_SHORT).show()
            } else {
                db.actualizarContacto(nombreOriginal!!, nombre, telefono, email)
                Toast.makeText(this, "Contacto actualizado", Toast.LENGTH_SHORT).show()
            }

            finish()
        }
    }
}