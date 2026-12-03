package com.example.segundoexamenproga3.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// La base de datos de la app: reune las 3 tablas y entrega sus DAO (MANUAL-PERSISTENCIA, paso 4).
@Database(
    entities = [ProductoEntity::class, TipoCambioEntity::class, PublicacionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productoDao(): ProductoDao
    abstract fun tipoCambioDao(): TipoCambioDao
    abstract fun publicacionDao(): PublicacionDao

    companion object {
        @Volatile
        private var instancia: AppDatabase? = null

        // Singleton: una sola instancia de la base de datos en toda la app.
        fun obtener(context: Context): AppDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mercado.db" // nombre del archivo SQLite dentro del telefono
                ).build().also { instancia = it }
            }
    }
}
