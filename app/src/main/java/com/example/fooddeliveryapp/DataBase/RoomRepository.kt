package com.example.fooddeliveryapp.DataBase

import androidx.lifecycle.LiveData
import kotlinx.coroutines.flow.Flow

class RoomRepository(val roomDao: RoomDao) {
  var readData: Flow<List<RoomTable>> = roomDao.getAll()
    suspend fun getInsert(roomTable: RoomTable){
        roomDao.insert(roomTable)
    }
    suspend fun getUpdate(id:Int,quantity:Int){
        roomDao.update(id,quantity)
    }
    suspend fun getDelete(id:Int){
        roomDao.delete(id)

    }

}