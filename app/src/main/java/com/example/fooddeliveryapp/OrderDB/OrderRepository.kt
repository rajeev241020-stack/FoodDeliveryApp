package com.example.fooddeliveryapp.OrderDB

import kotlinx.coroutines.flow.Flow

class OrderRepository(val orderDao: OrderDao) {
    val readData: Flow<List<OrderTable>> =orderDao.getAll()
    suspend fun insert(orderTable: OrderTable){
        orderDao.insert(orderTable)
    }
    suspend fun update(id: Int,price: String){
        orderDao.Update(id,price)
    }
    suspend fun  delete(id: Int){
        orderDao.Delete(id)
    }
}