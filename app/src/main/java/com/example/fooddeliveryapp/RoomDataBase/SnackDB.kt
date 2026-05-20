package com.example.fooddeliveryapp.RoomDataBase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import com.example.fooddeliveryapp.DataBase.RoomDataBase
import kotlinx.coroutines.CoroutineScope

@Database(entities = [SnackTable::class], version = 4, exportSchema = false)
abstract class SnackDB: RoomDatabase() {
    abstract fun getDao(): SnackDao

    companion object {
        //val migration= Migration(1,2){
//    database ->
//    database.execSQL("ALTER TABLE Snack ADD COLUMN quantity INTEGER")
//}
        @Volatile
        private var INSTANCE: SnackDB? = null
        fun DataBaseSn(context: Context,scope: CoroutineScope): SnackDB {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SnackDB::class.java,
                    "DataBaseSN"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}