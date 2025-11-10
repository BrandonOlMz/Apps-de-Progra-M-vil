package com.example.basededatosorm.appdatabase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.basededatosorm.Producto.Producto
import com.example.basededatosorm.productodao.ProductoDAO

//Driver
@Database(entities = [Producto::class], version = 1)
abstract class AppDatabbase: RoomDatabase() {
    abstract fun productoDao(): ProductoDAO
}

object DatabaseProvider {
    private var db: AppDatabbase? = null

    fun getDataBase(contexto: Context): AppDatabbase{
        if(db == null){
            db = Room.databaseBuilder(
                contexto.applicationContext,
                AppDatabbase::class.java,
                "Mi base").build()
        }
        return db!! //ASERCION DE VALOR NON NULL. GARANTIZA QUE LA BASE DE DATOS NO VA A ESTAR VACIA
    }
}