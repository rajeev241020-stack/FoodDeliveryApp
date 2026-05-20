package com.example.fooddeliveryapp

import android.media.MediaPlayer
import android.os.Bundle
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fooddeliveryapp.DataBase.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity2 : AppCompatActivity() {
    private lateinit var mediaPlayer: MediaPlayer
    var  TotALTime=0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        mediaPlayer= MediaPlayer.create(this@MainActivity2,R.raw.ride_it)
        mediaPlayer.setVolume(1F,1f)
        TotALTime=mediaPlayer.duration
        val play=findViewById<Button>(R.id.play)
        play.setOnClickListener {
            mediaPlayer.start()
        }
        val recycler=findViewById<RecyclerView>(R.id.recycler_view22)
        val conditions=findViewById<TextView>(R.id.text_condition)
        val condition="hello rajeev how are you ?"
        val stringSpan= SpannableString(condition)
        stringSpan.setSpan(ForegroundColorSpan(getColor(R.color.red)),7,condition.length,0)
        conditions.text=stringSpan
        recycler.layoutManager= LinearLayoutManager(this@MainActivity2, LinearLayoutManager.VERTICAL,false)

        val call= RetrofitClint.api.getAllProduct()
        call.enqueue(object : Callback<MyData>{
            override fun onResponse(p0: Call<MyData?>?, p1: Response<MyData?>?) {
                val ResponseBody=p1?.body()
                val productList=ResponseBody?.products

                if(productList!=null) {
                    val Adapter = ApiAdapter(this@MainActivity2, productList)
                    recycler.adapter = Adapter

                }

            }

            override fun onFailure(p0: Call<MyData?>?, p1: Throwable?) {
                Log.i("main activity",p1?.message?:"error")
            }
        })

    }
    object RetrofitClint{
        private const val base_Usl="https://dummyjson.com/"
        val api: ApiService by lazy {
            val Retrofits= Retrofit.Builder()
                .baseUrl(base_Usl)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            Retrofits.create(ApiService::class.java)
        }
    }

}