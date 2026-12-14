package com.istg.edu.ec.holamundo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)
        findViewById<TextView>(R.id.txtDetalleNombre).text = intent.getStringExtra("nombre").orEmpty()
        findViewById<TextView>(R.id.txtDetalleDescripcion).text = intent.getStringExtra("descripcion").orEmpty()
        findViewById<TextView>(R.id.txtDetalleCategoria).text = getString(R.string.categoria_formato, intent.getStringExtra("categoria").orEmpty())
    }
}
