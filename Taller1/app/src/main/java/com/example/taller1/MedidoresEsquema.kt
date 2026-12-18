package com.example.taller1

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class MedidoresEsquema(context: Context) :
    SQLiteOpenHelper(context, "medidores.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE registros_medidor (
                id INTEGER PRIMARY KEY,
                codigo_medidor TEXT NOT NULL,
                numero_medidor TEXT NOT NULL,
                barrio TEXT NOT NULL,
                latitud REAL NOT NULL,
                longitud REAL NOT NULL,
                fecha_registro INTEGER NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // La versión 1 todavía no requiere migraciones.
    }

    fun guardarMedidor(
        codigo: String,
        numero: String,
        barrio: String,
        latitud: Double,
        longitud: Double,
        fechaRegistro: Long
    ): Long {
        val valores = ContentValues().apply {
            put("codigo_medidor", codigo)
            put("numero_medidor", numero)
            put("barrio", barrio)
            put("latitud", latitud)
            put("longitud", longitud)
            put("fecha_registro", fechaRegistro)
        }

        return writableDatabase.insertOrThrow("registros_medidor", null, valores)
    }

    data class FilaHistorial(
        val codigo: String,
        val fechaRegistro: Long
    )

    fun listarHistorial(): List<FilaHistorial> {
        val registros = mutableListOf<FilaHistorial>()

        readableDatabase.query(
            "registros_medidor",
            arrayOf("codigo_medidor", "fecha_registro"),
            null,
            null,
            null,
            null,
            "fecha_registro DESC, id DESC"
        ).use { cursor ->
            while (cursor.moveToNext()) {
                registros.add(
                    FilaHistorial(
                        codigo = cursor.getString(0),
                        fechaRegistro = cursor.getLong(1)
                    )
                )
            }
        }

        return registros
    }
}
