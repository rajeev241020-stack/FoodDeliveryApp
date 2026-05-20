package com.example.fooddeliveryapp.DataBase

import android.app.Application
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.CoroutineScope


@Database(entities = [RoomTable::class], version = 5, exportSchema = false)
abstract class RoomDataBase: RoomDatabase(){
    abstract fun getDao(): RoomDao
    companion object{
        @Volatile
        private var INSTANCE: RoomDataBase?=null
        fun DataBase(context: Context,scope: CoroutineScope): RoomDataBase{
            if(INSTANCE==null) {
                synchronized(this) {
                    INSTANCE = Room.databaseBuilder(
                        context.applicationContext,
                        RoomDataBase::class.java,
                        "roomData"
                    )
                        .fallbackToDestructiveMigration()
                        .build()
                }
            }
            return INSTANCE!!
        }

    }

}