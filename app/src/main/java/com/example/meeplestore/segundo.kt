package com.example.meeplestore

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SegundoActivity : AppCompatActivity() {


    private lateinit var etCantCatan: EditText
    private lateinit var etCantCarcassonne: EditText
    private lateinit var etCantForest: EditText
    private lateinit var tvHeaderCartCount: TextView
    private lateinit var btnHeaderCart: View
    private lateinit var btnIrCarrito: Button
    private lateinit var btnAtras: Button


    private lateinit var btnRestarCatan: TextView
    private lateinit var btnSumarCatan: TextView
    private lateinit var btnRestarCarcassonne: TextView
    private lateinit var btnSumarCarcassonne: TextView
    private lateinit var btnRestarForest: TextView
    private lateinit var btnSumarForest: TextView


    private val stockCatan = 5
    private val stockCarcassonne = 6
    private val stockForest = 2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segundo)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        btnAtras = findViewById(R.id.btnAtras)
        etCantCatan = findViewById(R.id.etCantCatan)
        etCantCarcassonne = findViewById(R.id.etCantCarcassonne)
        etCantForest = findViewById(R.id.etCantForest)
        tvHeaderCartCount = findViewById(R.id.tvHeaderCartCount)
        btnHeaderCart = findViewById(R.id.btnHeaderCart)
        btnIrCarrito = findViewById(R.id.btnIrCarrito)

        btnRestarCatan = findViewById(R.id.btnRestarCatan)
        btnSumarCatan = findViewById(R.id.btnSumarCatan)
        btnRestarCarcassonne = findViewById(R.id.btnRestarCarcassonne)
        btnSumarCarcassonne = findViewById(R.id.btnSumarCarcassonne)
        btnRestarForest = findViewById(R.id.btnRestarForest)
        btnSumarForest = findViewById(R.id.btnSumarForest)


        aplicarRestriccionStock(etCantCatan, stockCatan)
        aplicarRestriccionStock(etCantCarcassonne, stockCarcassonne)
        aplicarRestriccionStock(etCantForest, stockForest)


        btnAtras.setOnClickListener {
            finish()
        }


        btnRestarCatan.setOnClickListener {
            modificarCantidad(etCantCatan, -1, stockCatan)
        }
        btnSumarCatan.setOnClickListener {
            modificarCantidad(etCantCatan, 1, stockCatan)
        }

        btnRestarCarcassonne.setOnClickListener {
            modificarCantidad(etCantCarcassonne, -1, stockCarcassonne)
        }
        btnSumarCarcassonne.setOnClickListener {
            modificarCantidad(etCantCarcassonne, 1, stockCarcassonne)
        }

        btnRestarForest.setOnClickListener {
            modificarCantidad(etCantForest, -1, stockForest)
        }
        btnSumarForest.setOnClickListener {
            modificarCantidad(etCantForest, 1, stockForest)
        }


        btnIrCarrito.setOnClickListener {
            procesarIrAlCarrito()
        }

        btnHeaderCart.setOnClickListener {
            procesarIrAlCarrito()
        }
    }

    private fun procesarIrAlCarrito() {
        val cantCatan = etCantCatan.text.toString().toIntOrNull() ?: 0
        val cantCarcassonne = etCantCarcassonne.text.toString().toIntOrNull() ?: 0
        val cantForest = etCantForest.text.toString().toIntOrNull() ?: 0

        if (cantCatan < 0 || cantCarcassonne < 0 || cantForest < 0) {
            Toast.makeText(this, "Las cantidades no pueden ser negativas", Toast.LENGTH_SHORT).show()
        } else if (cantCatan > stockCatan || cantCarcassonne > stockCarcassonne || cantForest > stockForest) {
            Toast.makeText(this, "Alguna cantidad supera el stock disponible", Toast.LENGTH_SHORT).show()
        } else if (cantCatan == 0 && cantCarcassonne == 0 && cantForest == 0) {
            Toast.makeText(this, "⚠️ Debe seleccionar al menos un producto para continuar", Toast.LENGTH_LONG).show()
        } else {
            val intento = Intent(this, TercerActivity::class.java)
            intento.putExtra("cantCatan", cantCatan)
            intento.putExtra("cantCarcassonne", cantCarcassonne)
            intento.putExtra("cantForest", cantForest)
            startActivity(intento)
        }
    }

    private fun modificarCantidad(editText: EditText, cambio: Int, stockMaximo: Int) {
        val actual = editText.text.toString().toIntOrNull() ?: 0
        val nuevo = actual + cambio

        if (nuevo < 0) {
            return
        }
        if (nuevo > stockMaximo) {
            Toast.makeText(this, "Stock máximo disponible: $stockMaximo unidades", Toast.LENGTH_SHORT).show()
            return
        }

        editText.setText(nuevo.toString())
        actualizarContadorHeader()
    }

    private fun aplicarRestriccionStock(editText: EditText, stockMaximo: Int) {
        editText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val input = s.toString().toIntOrNull() ?: 0
                if (input > stockMaximo) {
                    Toast.makeText(this@SegundoActivity, "Stock máximo disponible: $stockMaximo unidades", Toast.LENGTH_SHORT).show()
                    editText.removeTextChangedListener(this)
                    editText.setText(stockMaximo.toString())
                    editText.setSelection(editText.text.length)
                    editText.addTextChangedListener(this)
                }
                actualizarContadorHeader()
            }
        })
    }

    private fun actualizarContadorHeader() {
        val c1 = etCantCatan.text.toString().toIntOrNull() ?: 0
        val c2 = etCantCarcassonne.text.toString().toIntOrNull() ?: 0
        val c3 = etCantForest.text.toString().toIntOrNull() ?: 0
        val total = c1 + c2 + c3
        tvHeaderCartCount.text = total.toString()
    }
}