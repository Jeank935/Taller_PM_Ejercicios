package com.example.taller1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_main)
        setupNavigation()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupNavigation() {
        findViewById<Button>(R.id.button).setOnClickListener {
            startActivity(Intent(this, Home::class.java))
        }
        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            startActivity(Intent(this, Login::class.java))
        }
        findViewById<Button>(R.id.btnTarjetaPerfil).setOnClickListener {
            startActivity(Intent(this, TarjetaPerfil::class.java))
        }
        findViewById<Button>(R.id.btnTarjetaNoticia).setOnClickListener {
            startActivity(Intent(this, TarjetaNoticia::class.java))
        }
        findViewById<Button>(R.id.btnNotificacion).setOnClickListener {
            startActivity(Intent(this, Notificacion::class.java))
        }
        findViewById<Button>(R.id.btnCalculadora).setOnClickListener {
            startActivity(Intent(this, Calculadora::class.java))
        }
        findViewById<Button>(R.id.btnGps).setOnClickListener {
            startActivity(Intent(this, Gps::class.java))
        }
    }
}
