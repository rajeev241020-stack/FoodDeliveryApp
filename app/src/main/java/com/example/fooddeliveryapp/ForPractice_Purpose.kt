package com.example.fooddeliveryapp

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddeliveryapp.DataBase.RoomAdapter
import com.example.fooddeliveryapp.DataBase.RoomApplication
import com.example.fooddeliveryapp.DataBase.RoomDao
import com.example.fooddeliveryapp.DataBase.RoomData
import com.example.fooddeliveryapp.DataBase.RoomTable
import com.example.fooddeliveryapp.DataBase.ViewModelFactory
import com.example.fooddeliveryapp.DataBase.ViewModels
import com.example.fooddeliveryapp.Fragment.Cart_fragment
import com.example.fooddeliveryapp.Fragment.Menu_Fragment
import com.example.fooddeliveryapp.Fragment.Notification_Fragment
import com.example.fooddeliveryapp.Fragment.Profile_drawer
import com.example.fooddeliveryapp.databinding.ActivityForPracticePurposeBinding
import com.google.android.material.navigation.NavigationBarView

class ForPractice_Purpose : AppCompatActivity() {
    private lateinit var binding: ActivityForPracticePurposeBinding
    private lateinit var adapters: RoomAdapter
    private val viewModel: ViewModels by viewModels {
        ViewModelFactory((application as RoomApplication).repository)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityForPracticePurposeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.set.setOnClickListener {
//            val user = RoomTable(name = "rakalu", price = "$46")
//            viewModel.Add(user)
        }
        binding.recyclerRoom.layoutManager= LinearLayoutManager(this@ForPractice_Purpose,
            LinearLayoutManager.VERTICAL,false)
adapters= RoomAdapter(this@ForPractice_Purpose,{position->
    val del=viewModel.readData.value?.get(position)
    del.let { notes->

        viewModel.Delete(notes!!.id)

    }

})
binding.recyclerRoom.adapter=adapters

        viewModel.readData.observe(this@ForPractice_Purpose,{notes->
            notes.let {
                adapters.getAdapter(it)
                if(it.isEmpty()){

                }
            }
        })


    }
}



