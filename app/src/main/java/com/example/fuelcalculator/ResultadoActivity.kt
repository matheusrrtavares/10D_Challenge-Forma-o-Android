package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val valorTotal = intent.getDoubleExtra("CUSTO_TOTAL", 0.0)
        val distancia = intent.getIntExtra("DISTANCIA_VIAGEM", 0)
        val consumo = intent.getIntExtra("CONSUMO_LITRO", 0)
        val precoCombustivel = intent.getDoubleExtra("PRECO_COMBUSTIVEL", 0.0)

        val tvPrecoViagem = findViewById<TextView>(R.id.tvPrecoViagem)
        val tvResultadoDistancia = findViewById<TextView>(R.id.tvResultadoDistancia)
        val tvResultadoConsumo = findViewById<TextView>(R.id.tvResultadoConsumo)
        val tvResultadoPrecoCombustivel = findViewById<TextView>(R.id.tvResultadoPrecoCombustivel)
        val btnCalcularNovamente = findViewById<Button>(R.id.btnResultadoNovoCalculo)

        tvPrecoViagem.text = valorTotal.toString()
        tvResultadoDistancia.text = distancia.toString()
        tvResultadoConsumo.text = consumo.toString()
        tvResultadoPrecoCombustivel.text = precoCombustivel.toString()

        btnCalcularNovamente.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }


    }
}