package com.istg.edu.ec.holamundo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: DispositivoAdapter
    private var modoCuadricula = false
    private val dispositivos = mutableListOf(
        Dispositivo("Laptop", "Equipo portátil para trabajo y estudio.", "Computación"),
        Dispositivo("Teléfono", "Dispositivo móvil inteligente.", "Móvil"),
        Dispositivo("Tablet", "Pantalla táctil portátil.", "Móvil"),
        Dispositivo("Monitor", "Pantalla externa para computadora.", "Periférico"),
        Dispositivo("Teclado", "Dispositivo de entrada de texto.", "Periférico"),
        Dispositivo("Mouse", "Dispositivo apuntador.", "Periférico"),
        Dispositivo("Impresora", "Equipo para imprimir documentos.", "Oficina"),
        Dispositivo("Router", "Equipo para conectar redes.", "Redes")
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        modoCuadricula = savedInstanceState?.getBoolean(KEY_GRID) ?: false
        recycler = findViewById(R.id.recyclerDispositivos)
        adapter = DispositivoAdapter(dispositivos) { d ->
            startActivity(Intent(this, DetalleActivity::class.java).apply {
                putExtra("nombre", d.nombre); putExtra("descripcion", d.descripcion); putExtra("categoria", d.categoria)
            })
        }
        recycler.adapter = adapter
        aplicarLayoutManager()
        findViewById<Button>(R.id.btnCambiarVista).setOnClickListener {
            modoCuadricula = !modoCuadricula
            aplicarLayoutManager()
        }
        findViewById<Button>(R.id.btnAgregar).setOnClickListener {
            val campo = findViewById<EditText>(R.id.edtNuevoDispositivo)
            val nombre = campo.text.toString().trim()
            if (nombre.isEmpty()) { campo.error = getString(R.string.error_nombre); return@setOnClickListener }
            adapter.agregar(Dispositivo(nombre, "Dispositivo agregado por el usuario.", "Personalizado"))
            recycler.scrollToPosition(0)
            campo.text.clear()
            Toast.makeText(this, R.string.dispositivo_agregado, Toast.LENGTH_SHORT).show()
        }
    }
    private fun aplicarLayoutManager() {
        recycler.layoutManager = if (modoCuadricula) GridLayoutManager(this, resources.getInteger(R.integer.columnas_catalogo)) else LinearLayoutManager(this)
    }
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean(KEY_GRID, modoCuadricula)
        super.onSaveInstanceState(outState)
    }
    companion object { private const val KEY_GRID = "modo_cuadricula" }
}
