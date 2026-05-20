package com.example.fooddeliveryapp.RoomDataBase

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SnackDao {
    @Query("SELECT * FROM Snacks")
    fun getAll(): Flow<List<SnackTable>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun  insert(snackTable: SnackTable)

    @Query("UPDATE Snacks SET quantity=:quantity WHERE id=:id")
    suspend fun update(id: Int,quantity: Int)

    @Query("DELETE FROM Snacks WHERE id=:id")
    suspend fun delete(id: Int)
}