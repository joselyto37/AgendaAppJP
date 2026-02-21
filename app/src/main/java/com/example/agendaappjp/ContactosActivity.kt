package com.example.agendaappjp

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ContactosActivity : AppCompatActivity() {

    lateinit var db: DatabaseHelper
    lateinit var listView: ListView
    lateinit var etBuscar: EditText
    lateinit var btnAgregar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contactos)

        db = DatabaseHelper(this)

        listView = findViewById(R.id.listViewContactos)
        etBuscar = findViewById(R.id.etBuscar)
        btnAgregar = findViewById(R.id.btnAgregar)

        cargarContactos()

        btnAgregar.setOnClickListener {
            startActivity(Intent(this, AgregarContactoActivity::class.java))
        }

        // EDITAR
        listView.setOnItemClickListener { _, _, position, _ ->

            val item = listView.getItemAtPosition(position).toString()
            val partes = item.split(" - ")

            val intent = Intent(this, AgregarContactoActivity::class.java)
            intent.putExtra("nombre", partes[0])
            intent.putExtra("telefono", partes[1])
            intent.putExtra("email", partes[2])
            startActivity(intent)
        }

        // ELIMINAR
        listView.setOnItemLongClickListener { _, _, position, _ ->

            val item = listView.getItemAtPosition(position).toString()
            val nombre = item.split(" - ")[0]

            AlertDialog.Builder(this)
                .setTitle("Eliminar contacto")
                .setMessage("¿Desea eliminar este contacto?")
                .setPositiveButton("Sí") { _, _ ->
                    db.eliminarContacto(nombre)
                    cargarContactos()
                    Toast.makeText(this, "Contacto eliminado", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No", null)
                .show()

            true
        }

        // BUSQUEDA CORREGIDA
        etBuscar.addTextChangedListener(object : TextWatcher {

            override fun afterTextChanged(s: Editable?) {}

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

                val texto = s.toString()

                if (texto.isEmpty()) {
                    cargarContactos()
                } else {
                    val lista = db.buscarContacto(texto)
                    listView.adapter = ArrayAdapter(
                        this@ContactosActivity,
                        android.R.layout.simple_list_item_1,
                        lista
                    )
                }
            }
        })
    }

    override fun onResume() {
        super.onResume()
        cargarContactos()
    }

    private fun cargarContactos() {
        val lista = db.obtenerContactos()
        listView.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            lista
        )
    }
}