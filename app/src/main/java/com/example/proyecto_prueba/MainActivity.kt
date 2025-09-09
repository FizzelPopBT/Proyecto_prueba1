package com.example.proyecto_prueba

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val txbienvenido :TextView = findViewById(R.id.tx_bienvenido)
        val edusuario : EditText = findViewById(R.id.ed_usuario)
        val edcpassword : EditText = findViewById(R.id.ed_password)
        val btningresar: Button = findViewById(R.id.btn_ingresar)

        var usuario = "admin"
        var password = "admin123"

        btningresar.setOnClickListener{
            val  nombre = edusuario .text.toString()

            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("usuario", nombre)
            startActivity(intent)
        }


        // Javiela Maita, seccion 007D
        // Natalia Quiroz, seccion 0



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}