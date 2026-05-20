package com.example.fooddeliveryapp.OrderDB

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.fooddeliveryapp.DataBase.RoomDataBase
import kotlinx.coroutines.CoroutineScope

@Database(entities = [OrderTable::class], version = 6, exportSchema = true)
abstract class OrderDataBase: RoomDatabase() {
    abstract fun getDao(): OrderDao
    companion object{
        private var INSTANCE: OrderDataBase?=null
        fun getDatabase(context: Context,scope: CoroutineScope): OrderDataBase{
            return INSTANCE?:synchronized(this){
                val instance= Room.databaseBuilder(context.applicationContext, OrderDataBase::class.java,"OrderDB").fallbackToDestructiveMigration().build()
                INSTANCE=instance
                instance
            }
        }
    }
}