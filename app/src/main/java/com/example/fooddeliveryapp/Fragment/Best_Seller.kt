package com.example.fooddeliveryapp.Fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddeliveryapp.BestSellerAdapter
import com.example.fooddeliveryapp.CousinData
import com.example.fooddeliveryapp.Home_Activity
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.databinding.FragmentBestSellerBinding


class Best_Seller : Fragment() {
    private lateinit var binding: FragmentBestSellerBinding
    val bestList=arrayListOf<CousinData>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

   binding= FragmentBestSellerBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val arrayImage=arrayOf(R.drawable.bruschetta,R.drawable.prok,R.drawable.tacos,R.drawable.broccoli,R.drawable.iced_coffee,R.drawable.milk_cake)
        val arrayName=arrayOf("Sunny Bruschetta","Gourmet Grilled Skewers","Barbecue tacos","Broccoli lasagna","Snowy coffee","Milky cake")
        val arrayRating=arrayOf("5.0","4.0","3.5","4.5","4.7","3.7")
        val arrayPrice=arrayOf("$15.00","$12.00","$18.9","$53","$23.5","$13.00")
        val arrayContact="Lorem ipsum dolor sit amet, consectetur..."
        for (index in arrayImage.indices){
            val list= CousinData(arrayImage[index],arrayName[index],arrayRating[index],arrayPrice[index],arrayContact)
            bestList.add(list)
        }
        val Adapter= BestSellerAdapter(requireContext(),bestList)
        binding.bestSellerRecyclerview.layoutManager= GridLayoutManager(requireContext(),2,
            GridLayoutManager.VERTICAL,false)
        binding.bestSellerRecyclerview.adapter=Adapter
        binding.homeActivity.setOnClickListener {
            requireActivity().onBackPressed()


        }
    }

}