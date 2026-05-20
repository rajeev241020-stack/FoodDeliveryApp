package com.example.fooddeliveryapp

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fooddeliveryapp.databinding.ActivityDrawaerLayoutBinding

class drawaer_layout : AppCompatActivity() {
    private lateinit var Adapter: ListAdapter
    private lateinit var binding: ActivityDrawaerLayoutBinding
    val list=arrayListOf<Menu_data>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityDrawaerLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        list.add(Menu_data(R.drawable.card_icon,"Payment Methods"))
        list.add(Menu_data(R.drawable.card_icon,"Payment Methods"))
        list.add(Menu_data(R.drawable.card_icon,"Payment Methods"))
        Adapter = ListAdapter(this@drawaer_layout,list)
        binding.listView.adapter=Adapter
        Log.d("LISTSIZE", list.size.toString())
    }
}