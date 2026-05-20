package com.example.fooddeliveryapp.DataBase

import android.app.Application
import androidx.room.RoomDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.supervisorScope

class RoomApplication: Application() {
    private var applicationScope= CoroutineScope(SupervisorJob())
     val database by lazy { RoomDataBase.DataBase(this,applicationScope) }
     val repository by lazy { RoomRepository(database.getDao()) }
}