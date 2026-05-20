package com.example.fooddeliveryapp.RoomDataBase

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Snacks")
class SnackTable(
    @PrimaryKey(autoGenerate = true)
    val id: Int =0,
    val img: Int,
    val name: String,
    val rating: String,
    val price: String,
    val content: String,
    val quantity: Int = 1
)
