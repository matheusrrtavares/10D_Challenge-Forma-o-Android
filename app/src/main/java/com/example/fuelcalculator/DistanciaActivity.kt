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

class DistanciaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_distancia)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtDistanciaViagem = findViewById<EditText>(R.id.edtDistanciaViagem)
        val btnDistanciaViagem = findViewById<Button>(R.id.btnDistanciaViagemProximo)

        val toolbarDistancia = findViewById<MaterialToolbar>(R.id.toolbar_distancia)
        setSupportActionBar(toolbarDistancia)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        btnDistanciaViagem.setOnClickListener {
            val edtDistanciaViagemValor = edtDistanciaViagem.text.toString().toInt()
            val intent = Intent(this, ConsumoLitroActivity::class.java)
            intent.putExtra("DISTANCIA_VIAGEM", edtDistanciaViagemValor)
            startActivity(intent)
        }

    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            android.R.id.home ->{
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

}