package com.example.fooddeliveryapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fooddeliveryapp.Fragment.Fragment_viewpager2
import com.example.fooddeliveryapp.databinding.ActivitySignUpBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.collection.LLRBNode

class Sign_Up_Activity : AppCompatActivity() {
    private lateinit var Auth: FirebaseAuth
    private lateinit var Sign_up: EmailAndPassword
    private lateinit var database: DatabaseReference
    private lateinit var repository: Sign_UP_Repository
    private lateinit var binding: ActivitySignUpBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val condition="By continuing, you agree to \n" +
                " Terms of Use and Privacy Policy."
        val Spannablestring= SpannableString(condition)
        Spannablestring.setSpan(ForegroundColorSpan(Color.parseColor("#FF682F")),27,42,0)
        Spannablestring.setSpan(ForegroundColorSpan(Color.parseColor("#FF682F")),46,condition.length,0)
            binding.conditions.text=Spannablestring
        initialization()
            binding.logIn.setOnClickListener {
                startActivity(Intent(this@Sign_Up_Activity, Log_In_Page_Activity::class.java))
                finish()
            }
        binding.signUp.setOnClickListener {
           val user=repository.getSignUpRepository()
            val key = database.push().key
            if(user.Email.isEmpty() || user.Password.isEmpty() || user.full_Name.isEmpty() || user.Number.isEmpty() || user.Date_Of_Birth.isEmpty()){
                Toast.makeText(this@Sign_Up_Activity,"enter the data", Toast.LENGTH_LONG).show()
            }else {
                if(user.Password.matches(Regex("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*\\W)(?!.* ).{8,16}$"))) {
                    database.child(key!!).setValue(user).addOnSuccessListener {
                        Sign_up.getSign_Up(arrayListOf(user.Email, user.Password)) {
                            supportFragmentManager.beginTransaction().replace(
                                R.id.sign_up_container,
                                Fragment_viewpager2()
                            ).addToBackStack(null).commit()
                            finish()
                        }
                        Toast.makeText(this@Sign_Up_Activity, "set data", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }
    private fun initialization(){
        Auth= Firebase.auth
        Sign_up= EmailAndPassword(Firebase.auth)
        repository= Sign_UP_Repository(binding)
        database= FirebaseDatabase.getInstance().getReference("DataSave")
    }
}