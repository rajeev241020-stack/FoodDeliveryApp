package com.example.fooddeliveryapp.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.LinearLayout
import androidx.lifecycle.lifecycleScope
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.databinding.FragmentBoarding1ABinding
import com.example.fooddeliveryapp.databinding.FragmentBoarding1BBinding
import kotlinx.coroutines.launch

class Boarding_1_B : Fragment() {
 private  var binding: FragmentBoarding1BBinding?=null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
      binding= FragmentBoarding1BBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
       val easy_payment_translate= AnimationUtils.loadAnimation(requireContext(),R.anim.translate_food)
        val payment_easy=view.findViewById<LinearLayout>(R.id.easy_payment_animation)
        viewLifecycleOwner.lifecycleScope.launch {
            getAnimation(payment_easy,easy_payment_translate)
        }
        binding?.easyPaymentAnimation?.nextBt2?.setOnClickListener {
            binding?.easyPaymentHide?.visibility= View.GONE
            parentFragmentManager.beginTransaction().replace(R.id.easy_payment_container,
                Fast_Delivery()).addToBackStack(null).commit()
        }
    }
    private suspend fun getAnimation(view: View,animation: Animation){
        view.startAnimation(animation.apply {
            duration=3000
        })
    }
}