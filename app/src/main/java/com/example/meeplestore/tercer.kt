package com.example.meeplestore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TercerActivity : AppCompatActivity() {

    private lateinit var btnAtras: Button
    private lateinit var tvClienteInfo: TextView
    private lateinit var tvPagoInfo: TextView
    private lateinit var tvDetalleProductos: TextView
    private lateinit var tvSubtotal: TextView
    private lateinit var tvIva: TextView
    private lateinit var tvEnvio: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvHeaderCartCount: TextView
    private lateinit var btnFinalizar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tercer)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        btnAtras = findViewById(R.id.btnAtras)
        tvClienteInfo = findViewById(R.id.tvClienteInfo)
        tvPagoInfo = findViewById(R.id.tvPagoInfo)
        tvDetalleProductos = findViewById(R.id.tvDetalleProductos)
        tvSubtotal = findViewById(R.id.tvSubtotal)
        tvIva = findViewById(R.id.tvIva)
        tvEnvio = findViewById(R.id.tvEnvio)
        tvTotal = findViewById(R.id.tvTotal)
        tvHeaderCartCount = findViewById(R.id.tvHeaderCartCount)
        btnFinalizar = findViewById(R.id.btnFinalizar)


        btnAtras.setOnClickListener {
            finish()
        }


        val bundle = intent.extras
        val cantCatan = bundle?.getInt("cantCatan") ?: 2
        val cantCarcassonne = bundle?.getInt("cantCarcassonne") ?: 0
        val cantForest = bundle?.getInt("cantForest") ?: 1


        val totalUnidades = cantCatan + cantCarcassonne + cantForest
        tvHeaderCartCount.text = totalUnidades.toString()


        val precioCatan = 29990
        val precioCarcassonne = 29990
        val precioForest = 32990
        val costoEnvio = 3990


        val cliente = "Juan Pérez"
        val direccion = "Av. Providencia #1234, Santiago"
        val tarjetaVisa = "Visa **** **** **** 4821"
        val numeroOrden = "#MP-10482"

        tvClienteInfo.text = "Cliente: $cliente\nDirección: $direccion\nOrden: $numeroOrden"
        tvPagoInfo.text = "💳 Método de Pago: $tarjetaVisa"


        val subtotalCatan = cantCatan * precioCatan
        val subtotalCarcassonne = cantCarcassonne * precioCarcassonne
        val subtotalForest = cantForest * precioForest

        val subtotalNeto = subtotalCatan + subtotalCarcassonne + subtotalForest
        val iva = (subtotalNeto * 0.19).toInt()
        val totalFinal = subtotalNeto + iva + costoEnvio


        var detalleProductos = ""

        if (cantCatan > 0) {
            detalleProductos += "• Catán Original: $cantCatan u. x $$precioCatan = $$subtotalCatan\n"
        }

        if (cantCarcassonne > 0) {
            detalleProductos += "• Carcassonne: $cantCarcassonne u. x $$precioCarcassonne = $$subtotalCarcassonne\n"
        }

        if (cantForest > 0) {
            detalleProductos += "• Forest Shuffle: $cantForest u. x $$precioForest = $$subtotalForest\n"
        }

        if (detalleProductos.isEmpty()) {
            detalleProductos = "No hay productos en el carrito."
        }

        tvDetalleProductos.text = detalleProductos.trim()

        tvSubtotal.text = "Subtotal Neto: $$subtotalNeto"
        tvIva.text = "IVA (19%): $$iva"
        tvEnvio.text = "Costo de Envío: $$costoEnvio"
        tvTotal.text = "TOTAL PAGADO: $$totalFinal"


        btnFinalizar.setOnClickListener {
            Toast.makeText(this, "¡Pago procesado con éxito con $tarjetaVisa! Gracias por su compra.", Toast.LENGTH_LONG).show()
            val intento = Intent(this, MainActivity::class.java)
            intento.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intento)
        }
    }
}