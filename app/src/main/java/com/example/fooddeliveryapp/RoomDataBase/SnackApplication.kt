package com.example.fooddeliveryapp.RoomDataBase

import android.app.Application
import com.example.fooddeliveryapp.DataBase.RoomDataBase
import com.example.fooddeliveryapp.DataBase.RoomRepository
import com.example.fooddeliveryapp.OrderDB.OrderDataBase
import com.example.fooddeliveryapp.OrderDB.OrderRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class SnackApplication: Application() {
    val applicationScope= CoroutineScope(SupervisorJob())
    val database by lazy { SnackDB.DataBaseSn(this,applicationScope) }
    val repositoryS by lazy { SnackRepository(database.getDao()) }

    val databaseS by lazy { RoomDataBase.DataBase(this,applicationScope) }
    val repositorySSSS by lazy { RoomRepository(databaseS.getDao()) }


    val DataBase by lazy { OrderDataBase.getDatabase(this,applicationScope) }
    val Repository by lazy { OrderRepository(DataBase.getDao()) }
}