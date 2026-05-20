package com.example.fooddeliveryapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fooddeliveryapp.Fragment.Sign_In_Fragment
import com.example.fooddeliveryapp.databinding.ActivityLaunchWelocomeScreenBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class Launch_welocome_Screen : AppCompatActivity() {
    private lateinit var binding: ActivityLaunchWelocomeScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLaunchWelocomeScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        CoroutineScope(Dispatchers.IO).launch {
            binding.logInBt.setOnClickListener {
                binding.screenHideWelcome.visibility = View.GONE
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_containers, Sign_In_Fragment()).addToBackStack(null)
                    .commit()

            }
        }
        binding.signUp123.setOnClickListener {
            startActivity(Intent(this@Launch_welocome_Screen, Sign_Up_Activity::class.java))
        }

        onBackPressedDispatcher.addCallback(object : OnBackPressedCallback(true){
            override fun handleOnBackPressed() {
                if(supportFragmentManager.backStackEntryCount>0){
                    supportFragmentManager.popBackStack()
                    binding.screenHideWelcome.visibility= View.VISIBLE
                }else{
                    finish()
                }
            }
        })

    }
}