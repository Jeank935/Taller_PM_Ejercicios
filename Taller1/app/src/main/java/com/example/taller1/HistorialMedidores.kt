package com.example.taller1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


import android.database.sqlite.SQLiteException
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.Toast
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class HistorialMedidores : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_historial_medidores)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        cargarHistorial()
    }
    private fun cargarHistorial() {
        val lista = findViewById<ListView>(R.id.lvMedidores)
        val contexto = applicationContext

        Thread {
            val filas = try {
                val formato = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

                MedidoresEsquema(contexto).use { esquema ->
                    esquema.listarHistorial().map { registro ->
                        mapOf(
                            "codigo" to registro.codigo,
                            "fecha" to formato.format(Date(registro.fechaRegistro))
                        )
                    }
                }
            } catch (error: SQLiteException) {
                null
            }

            runOnUiThread {
                if (isFinishing || isDestroyed) return@runOnUiThread

                if (filas == null) {
                    Toast.makeText(this, "No se pudo cargar el historial", Toast.LENGTH_SHORT).show()
                    return@runOnUiThread
                }

                lista.adapter = SimpleAdapter(
                    this,
                    filas,
                    R.layout.item_medidor,
                    arrayOf("codigo", "fecha"),
                    intArrayOf(R.id.tvCodigoRegistro, R.id.tvFechaRegistro)
                )
            }
        }.start()
    }
}