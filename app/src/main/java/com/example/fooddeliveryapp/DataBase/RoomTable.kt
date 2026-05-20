package com.example.fooddeliveryapp.DataBase

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Room")
class RoomTable (
    @PrimaryKey(autoGenerate = true)
    val id: Int=0,
    val img:Int,
    val name: String,
    val price: String,
    var quantity:Int=1
)