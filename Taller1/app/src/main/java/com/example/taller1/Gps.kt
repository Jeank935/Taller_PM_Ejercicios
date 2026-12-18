package com.example.taller1

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import android.content.Intent

import android.database.sqlite.SQLiteException
import android.location.Location
import android.widget.EditText
import android.widget.Toast

class Gps : AppCompatActivity() {

    private lateinit var clienteUbicacion: FusedLocationProviderClient
    private lateinit var tvUbicacion: TextView
    private var ubicacionMedidor: Location? = null
    private val solicitarPermisos = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permisos ->
        if (permisos.values.any { it }) {
            obtenerUbicacion()
        } else {
            tvUbicacion.text = "Permiso de ubicación denegado"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_gps)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { vista, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets

        }

        clienteUbicacion = LocationServices.getFusedLocationProviderClient(this)
        tvUbicacion = findViewById(R.id.tvUbicacion)

        findViewById<Button>(R.id.btnObtenerUbicacion).setOnClickListener {
            obtenerUbicacion()
        }

        findViewById<Button>(R.id.btnRegresarGps).setOnClickListener {
            finish()
        }
        findViewById<Button>(R.id.btnVerHistorial).setOnClickListener {
            startActivity(Intent(this, HistorialMedidores::class.java))
        }
        val btnGuardar = findViewById<Button>(R.id.btnGuardarMedidor)

        btnGuardar.setOnClickListener {
            guardarRegistro(btnGuardar)
        }
    }

    private fun obtenerUbicacion() {
        if (
            checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) !=
            PackageManager.PERMISSION_GRANTED &&
            checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            solicitarPermisos.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
            return
        }
        ubicacionMedidor = null
        tvUbicacion.text = "Buscando ubicación…"

        clienteUbicacion.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnCompleteListener(this) { tarea ->
                val ubicacion = if (tarea.isSuccessful) tarea.result else null
                ubicacionMedidor = ubicacion
                if (ubicacion != null) {
                    findViewById<TextView>(R.id.tvLatitud).text =
                        "Latitud\n${ubicacion.latitude}"

                    findViewById<TextView>(R.id.tvLongitud).text =
                        "Longitud\n${ubicacion.longitude}"

                    tvUbicacion.text = ""
                } else {
                    findViewById<TextView>(R.id.tvLatitud).text = "Latitud\n—"
                    findViewById<TextView>(R.id.tvLongitud).text = "Longitud\n—"
                    tvUbicacion.text = "No se obtuvo la ubicación. Inténtalo de nuevo."
                }
            }

    }
    private fun guardarRegistro(btnGuardar: Button) {
        val codigo = findViewById<EditText>(R.id.etCodigoMedidor).text.toString().trim()
        val numero = findViewById<EditText>(R.id.etNumeroMedidor).text.toString().trim()
        val barrio = findViewById<EditText>(R.id.etBarrio).text.toString().trim()

        if (codigo.isBlank() || numero.isBlank() || barrio.isBlank()) {
            Toast.makeText(this, "Completa el código, número y barrio", Toast.LENGTH_SHORT).show()
            return
        }

        val ubicacion = ubicacionMedidor
        if (ubicacion == null) {
            Toast.makeText(this, "Primero pulsa Obtener ubicación", Toast.LENGTH_SHORT).show()
            return
        }

        val fechaRegistro = System.currentTimeMillis()
        val contexto = applicationContext
        btnGuardar.isEnabled = false

        Thread {
            val mensaje = try {
                MedidoresEsquema(contexto).use { esquema ->
                    esquema.guardarMedidor(
                        codigo = codigo,
                        numero = numero,
                        barrio = barrio,
                        latitud = ubicacion.latitude,
                        longitud = ubicacion.longitude,
                        fechaRegistro = fechaRegistro
                    )
                }
                "Medidor guardado"
            } catch (error: SQLiteException) {
                "No se pudo guardar el medidor"
            }

            runOnUiThread {
                if (!isFinishing && !isDestroyed) {
                    btnGuardar.isEnabled = true
                    Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
                }
            }
        }.start()
    }
}