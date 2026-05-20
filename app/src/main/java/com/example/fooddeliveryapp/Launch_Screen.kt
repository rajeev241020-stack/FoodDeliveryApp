package com.example.fooddeliveryapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.Placeholder
import androidx.core.text.set
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fooddeliveryapp.databinding.ActivityLaunchScreenBinding

class Launch_Screen : AppCompatActivity() {
    private lateinit var binding: ActivityLaunchScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityLaunchScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val condition="YUMQUICK"
        binding.conditions.visibility= View.GONE
        val spannableString= SpannableString(condition)
        spannableString.setSpan(ForegroundColorSpan(Color.parseColor("#FF642F")),0,3,0)
        spannableString.setSpan(ForegroundColorSpan(Color.parseColor("#FFFFFF")),3,8,0)
binding.conditions.text=spannableString
        Handler(Looper.getMainLooper()).postDelayed({
          val intent= Intent(this@Launch_Screen, Launch_welocome_Screen::class.java)
            startActivity(intent)
        },3000)
    }
}