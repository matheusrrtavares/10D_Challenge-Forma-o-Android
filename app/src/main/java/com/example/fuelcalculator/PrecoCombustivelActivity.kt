package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class PrecoCombustivelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_preco_combustivel)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtPrecoCombustivel = findViewById<EditText>(R.id.edtPrecoCombustivel)
        val btnPrecoCombustivel = findViewById<Button>(R.id.btnCalcular)

        //Recuperar dados tela anterior

        val distanciaViagem = intent.getIntExtra("DISTANCIA_VIAGEM", 0)
        val consumoLitro = intent.getIntExtra("CONSUMO_LITRO", 0)

        val toolbarCombustivelPreco = findViewById<MaterialToolbar>(R.id.toolbar_preco_combustivel)
        setSupportActionBar(toolbarCombustivelPreco)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        btnPrecoCombustivel.setOnClickListener {

            val precoCombustivel = edtPrecoCombustivel.text.toString().toDouble()

            val distancia = distanciaViagem
            val consumo = consumoLitro
            val precoLitro = precoCombustivel

            val litrosNecessario = distancia / consumoLitro
            val custoTotal = litrosNecessario * precoLitro

            val intent = Intent(this, ResultadoActivity::class.java)
            intent.putExtra("DISTANCIA_VIAGEM", distancia)
            intent.putExtra("CONSUMO_LITRO", consumo)
            intent.putExtra("PRECO_COMBUSTIVEL", precoLitro)
            intent.putExtra("CUSTO_TOTAL", custoTotal)
            startActivity(intent)

        }

    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

}