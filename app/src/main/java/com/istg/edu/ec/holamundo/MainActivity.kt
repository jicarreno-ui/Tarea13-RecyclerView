package com.istg.edu.ec.holamundo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: DispositivoAdapter
    private lateinit var titulo: TextView
    private var modoCuadricula = false

    private val dispositivos = mutableListOf(
        Dispositivo("Laptop", "Equipo portátil para trabajo, estudio y programación.", "Computación"),
        Dispositivo("Teléfono inteligente", "Dispositivo móvil para comunicación y aplicaciones.", "Móvil"),
        Dispositivo("Tablet", "Pantalla táctil portátil para leer y trabajar.", "Móvil"),
        Dispositivo("Monitor", "Pantalla externa para visualizar contenido.", "Periférico"),
        Dispositivo("Teclado", "Accesorio de entrada para escribir información.", "Periférico"),
        Dispositivo("Mouse", "Dispositivo apuntador para controlar el cursor.", "Periférico"),
        Dispositivo("Impresora", "Equipo para imprimir documentos e imágenes.", "Oficina"),
        Dispositivo("Router", "Equipo que distribuye conexión a una red.", "Redes")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        modoCuadricula = savedInstanceState?.getBoolean(KEY_GRID) ?: false
        recycler = findViewById(R.id.recyclerDispositivos)
        titulo = findViewById(R.id.txtTituloCatalogo)

        adapter = DispositivoAdapter(
            dispositivos,
            onClick = { dispositivo ->
                startActivity(Intent(this, DetalleActivity::class.java).apply {
                    putExtra(DetalleActivity.EXTRA_NOMBRE, dispositivo.nombre)
                    putExtra(DetalleActivity.EXTRA_DESCRIPCION, dispositivo.descripcion)
                    putExtra(DetalleActivity.EXTRA_CATEGORIA, dispositivo.categoria)
                })
            },
            onCountChanged = { cantidad -> actualizarContador(cantidad) }
        )
        recycler.adapter = adapter
        actualizarContador(adapter.itemCount)
        aplicarLayoutManager()

        findViewById<Button>(R.id.btnCambiarVista).setOnClickListener {
            modoCuadricula = !modoCuadricula
            aplicarLayoutManager()
        }

        findViewById<Button>(R.id.btnAgregar).setOnClickListener {
            val campo = findViewById<EditText>(R.id.edtNuevoDispositivo)
            val nombre = campo.text.toString().trim()
            if (nombre.isEmpty()) {
                campo.error = getString(R.string.error_nombre)
                return@setOnClickListener
            }
            adapter.agregar(
                Dispositivo(nombre, "Dispositivo agregado por el usuario.", "Personalizado")
            )
            recycler.scrollToPosition(0)
            campo.text.clear()
            Toast.makeText(this, R.string.dispositivo_agregado, Toast.LENGTH_SHORT).show()
        }
    }

    private fun actualizarContador(cantidad: Int) {
        titulo.text = getString(R.string.titulo_catalogo_con_cantidad, cantidad)
    }

    private fun aplicarLayoutManager() {
        recycler.layoutManager = if (modoCuadricula) {
            GridLayoutManager(this, resources.getInteger(R.integer.columnas_catalogo))
        } else {
            LinearLayoutManager(this)
        }
        findViewById<Button>(R.id.btnCambiarVista).text =
            if (modoCuadricula) getString(R.string.vista_lista)
            else getString(R.string.vista_cuadricula)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean(KEY_GRID, modoCuadricula)
        super.onSaveInstanceState(outState)
    }

    companion object {
        private const val KEY_GRID = "modo_cuadricula"
    }
}
