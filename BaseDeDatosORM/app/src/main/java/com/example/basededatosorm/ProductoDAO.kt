package com.example.basededatosorm.productodao

import androidx.room.*
import androidx.room.Query
import androidx.room.Insert
import androidx.room.Delete
import androidx.room.Update
import com.example.basededatosorm.Producto.Producto

//Este es el intermediario
@Dao
interface ProductoDAO {
    @Query("SELECT * FROM Producto")
    suspend fun obtenerTodos(): List<Producto> //Son operaciones de ejecucion
    @Insert
    suspend fun insertar (producto: Producto)
    @Delete
    suspend fun eliminar (producto: Producto)
    @Update
    suspend fun actualizar (producto: Producto)
}