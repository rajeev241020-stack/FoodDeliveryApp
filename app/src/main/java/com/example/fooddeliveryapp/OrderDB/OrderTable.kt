package com.example.fooddeliveryapp.OrderDB

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "ORDER")
class OrderTable(
    @PrimaryKey(autoGenerate = true)
    val id:Int,
    val img: Int,
    val title: String,
    val price: String
)