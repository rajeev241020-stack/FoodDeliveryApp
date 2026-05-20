package com.example.fooddeliveryapp.RoomDataBase

import androidx.annotation.WorkerThread
import kotlinx.coroutines.flow.Flow

class SnackRepository(val snackDao: SnackDao) {

  val readData: Flow<List<SnackTable>> =snackDao.getAll()

    suspend fun getDelete(id: Int){
        snackDao.delete(id)
    }

    suspend fun getUpdate(id: Int,quantity: Int){
        snackDao.update(id,quantity)
    }

    suspend fun getInsert(snackTable: SnackTable){
        snackDao.insert(snackTable)
    }
}