package com.example.fooddeliveryapp.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.widget.Adapter
import android.widget.LinearLayout
import androidx.cardview.widget.CardView
import androidx.lifecycle.lifecycleScope
import androidx.viewpager2.widget.ViewPager2
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.ViewPager_Adapter
import com.example.fooddeliveryapp.databinding.FragmentBoarding1ABinding
import com.example.fooddeliveryapp.databinding.FragmentSignInBinding
import com.google.android.material.animation.AnimationUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class Boarding_1_A : Fragment() {

private  var binding: FragmentBoarding1ABinding?=null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding= FragmentBoarding1ABinding.inflate(inflater,container,false)
       return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val order_food=view.findViewById<LinearLayout>(R.id.order_for_food_animation)
        val translate_Order= android.view.animation.AnimationUtils.loadAnimation(requireContext(),R.anim.translate_food)
        CoroutineScope(Dispatchers.Main).launch {
            animation(order_food,translate_Order)
        }
        binding?.orderForFoodAnimation?.nextBt1?.setOnClickListener {
             binding?.boarding1Hide?.visibility= View.GONE
            parentFragmentManager.beginTransaction().replace(R.id.boarding_1_container,
                Boarding_1_B()).addToBackStack(null).commit()
        }


    }


private suspend fun animation(view: View,animation: Animation){
    view.startAnimation(animation.apply {
        duration=3000
    })
    }
}