package com.istg.edu.ec.holamundo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val nombre = intent.getStringExtra(EXTRA_NOMBRE).orEmpty()
        val descripcion = intent.getStringExtra(EXTRA_DESCRIPCION).orEmpty()
        val categoria = intent.getStringExtra(EXTRA_CATEGORIA).orEmpty()

        findViewById<TextView>(R.id.txtNombreDetalle).text = nombre
        findViewById<TextView>(R.id.txtDescripcionDetalle).text = descripcion
        findViewById<TextView>(R.id.txtCategoriaDetalle).text = getString(R.string.categoria_formato, categoria)
        findViewById<TextView>(R.id.txtIconoDetalle).text = when (categoria.lowercase()) {
            "computación" -> "💻"
            "móvil" -> "📱"
            "periférico" -> "🖥️"
            "oficina" -> "🖨️"
            "redes" -> "📡"
            else -> "🔌"
        }
    }

    companion object {
        const val EXTRA_NOMBRE = "nombre"
        const val EXTRA_DESCRIPCION = "descripcion"
        const val EXTRA_CATEGORIA = "categoria"
    }
}
