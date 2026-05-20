package com.example.fooddeliveryapp.Fragment

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.lifecycle.lifecycleScope
import com.example.fooddeliveryapp.ForPractice_Purpose
import com.example.fooddeliveryapp.Home_Activity
import com.example.fooddeliveryapp.Log_In_Page_Activity
import com.example.fooddeliveryapp.MainActivity
import com.example.fooddeliveryapp.MenuAdapter
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.databinding.FragmentFastDeliveryBinding
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class Fast_Delivery : Fragment() {

private lateinit var binding: FragmentFastDeliveryBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var crdential: CredentialManager
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentFastDeliveryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val easy_payment_translate= AnimationUtils.loadAnimation(requireContext(),R.anim.translate_food)
        val Fast_Delivery=view.findViewById<LinearLayout>(R.id.fast_delivery_animation)
        val but3=view.findViewById<AppCompatButton>(R.id.next_bt_3)
        viewLifecycleOwner.lifecycleScope.launch {
            getAnimation(Fast_Delivery,easy_payment_translate)
        }
         but3.setOnClickListener {
             Log.d("APP_TEST","Button Clicked")
                val intent = Intent(requireContext(), Log_In_Page_Activity::class.java)
                startActivity(intent)

            }

    }
    private suspend fun getAnimation(view: View,animation: Animation){
        view.startAnimation(animation.apply {
            duration=3000
        })
    }

}