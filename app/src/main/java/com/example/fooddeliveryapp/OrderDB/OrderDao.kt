package com.example.fooddeliveryapp.OrderDB

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    @Query("SELECT * FROM `ORDER`")
    fun getAll(): Flow<List<OrderTable>>
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(orderTable: OrderTable)
    @Query("DELETE FROM `ORDER` WHERE id=:id")
    suspend fun Delete (id: Int)
    @Query("UPDATE `ORDER` SET PRICE=:price WHERE id=:id")
    suspend fun Update(id:Int,price: String)
}