package com.example.fooddeliveryapp.DataBase

import com.example.fooddeliveryapp.MyData
import retrofit2.Call

import retrofit2.http.GET

interface ApiService {
    @GET("Product")
    fun getAllProduct(): Call<MyData>
}