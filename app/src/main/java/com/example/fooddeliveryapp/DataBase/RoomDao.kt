package com.example.fooddeliveryapp.DataBase

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface RoomDao {
    @Query("SELECT * FROM Room")
     fun getAll(): Flow<List<RoomTable>>
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(roomTable: RoomTable)
    @Query("Update Room SET quantity=:quantity WHERE id=:id")
    suspend fun update(id:Int,quantity:Int)
   @Query("DELETE FROM Room WHERE id=:id")
    suspend fun delete(id: Int)
}