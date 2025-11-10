package com.example.auxiliarsqlite

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AuxiliarSqlite (contexto: Context): SQLiteOpenHelper(contexto,
    "MiBase", null, 1) {
    override fun onCreate(db: SQLiteDatabase) { //quitar el ?, Se ejecuta para crear la base de datos
        var query = "CREATE TABLE Producto (\n" +
                "\tid INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "\tnombre TEXT NOT NULL,\n" +
                "\tprecio DOUBLE NOT NULL,\n" +
                "\tdescripción TEXT\n" +
                ")"
        db.execSQL(query)
    }

    override fun onUpgrade ( //Se ejecuta para hacer las actualizaciones pertinentes
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        TODO("Not yet implemented")
    }

}
