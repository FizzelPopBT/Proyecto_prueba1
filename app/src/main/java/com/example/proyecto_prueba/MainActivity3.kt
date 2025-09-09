package com.example.proyecto_prueba

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)

        val ednumero: EditText = findViewById(R.id.ed_numero)
        val txresultado: TextView = findViewById(R.id.tx_resultado)
        val btnresultado: Button = findViewById(R.id.btn_resultado)

        btnresultado.setOnClickListener {
            val ednumero = ednumero.text.toString().toInt()
            val resultado = ednumero/1.852
            txresultado.text = "Resultado: $resultado"
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}