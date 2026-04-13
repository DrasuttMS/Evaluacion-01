package com.example.restaurant

import android.os.Bundle
import android.widget.EditText
import android.widget.Switch
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Precios y Controles
        val valorPastelDeChoclo = 12000
        val valorCazuela = 10000

        val ctdPastel = findViewById<EditText>(R.id.etCtdPastel)
        val etSubTotalPastel = findViewById<EditText>(R.id.etTotalPastel)

        val ctdCazuela = findViewById<EditText>(R.id.etCtdCazuela)
        val etSubTotalCazuela = findViewById<EditText>(R.id.etTotalCazuela)

        // Controladores
        val etCostoTotalComida = findViewById<EditText>(R.id.etCostoTotalComida)
        val swPropina = findViewById<Switch>(R.id.swPropina)
        val etValorPropina = findViewById<EditText>(R.id.etConSinPropina)
        val etTotalPagar = findViewById<EditText>(R.id.etPrecioTotalFinal)

        //Función para calcular Subtotales, Propina y Total Final
        fun actualizarCuentas() {
            val cantPastel = ctdPastel.text.toString().toIntOrNull() ?: 0
            val cantCazuela = ctdCazuela.text.toString().toIntOrNull() ?: 0

            // Suma de los platos
            val sumaComida = (cantPastel * valorPastelDeChoclo) + (cantCazuela * valorCazuela)
            etCostoTotalComida.setText("$ $sumaComida")

            // Lógica del Switch para la propina (10%)
            val propina = if (swPropina.isChecked) (sumaComida * 0.10).toInt() else 0
            etValorPropina.setText("$ $propina")

            // Total Final Independiente
            val totalFinal = sumaComida + propina
            etTotalPagar.setText("$ $totalFinal")
        }

        // Funcionalidad del Switch, si se activa/desactiva, recalcula la propina y el total
        swPropina.setOnCheckedChangeListener { _, _ ->
            actualizarCuentas()
        }

        // Depende de la cantidad ingresada recalcula
        ctdPastel.doAfterTextChanged { text ->
            val cantidad = text.toString().toIntOrNull() ?: 0
            etSubTotalPastel.setText("$ ${cantidad * valorPastelDeChoclo}")
            actualizarCuentas()
        }

        ctdCazuela.doAfterTextChanged { text ->
            val cantidad = text.toString().toIntOrNull() ?: 0
            etSubTotalCazuela.setText("$ ${cantidad * valorCazuela}")
            actualizarCuentas()
        }
    }
}