package com.example.fooddeliveryapp.Fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddeliveryapp.CousinAdapter
import com.example.fooddeliveryapp.CousinData
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.Snacks_Details_Actvity
import com.example.fooddeliveryapp.databinding.FragmentDessertBinding
import com.example.fooddeliveryapp.databinding.FragmentVeganBinding

class Dessert_Fragment : Fragment() {
    private lateinit var binding: FragmentDessertBinding
    private lateinit var CousinAdapter: CousinAdapter
    val dessertList = arrayListOf<CousinData>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentDessertBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
//        dessertList.add(CousinData(R.drawable.chocolate,"chocolate brownie","5.0","$15.00","premium cocoa, melted chocolate, and a hint of vanilla, creating a moist, fudgy center with a crisp, crackly top."))
//        dessertList.add(CousinData(R.drawable.macroans,"macarons","4.0","$12.99","Delicate vanilla and chocolate macarons, featuring a crisp outer shell and a smooth."))
//        dessertList.add(CousinData(R.drawable.ice_cream,"Strawberry Shake","4.7","$15.00","Tortilla Chips With Toppins"))
//        dessertList.add(CousinData(R.drawable.prok,"Pork Skewer","4.0","$12.99","Marinated in a rich blend of herbs and spices, then grilled to perfection, served with a side of zesty dipping sauce."))
        val arrayImage =
            arrayOf(R.drawable.chocolate, R.drawable.macroans, R.drawable.pizza, R.drawable.prok)
        val arrayName = arrayOf("chocolate brownie", "macarons", "Ches Pizza", "Pork Skewer")
        val arrayRating = arrayOf("5,0", "4.7", "3.6", "5.0")
        val arrayPrice = arrayOf("$15.00", "$12.99", "$23.23", "$13.43")
        val arrayDetails = arrayOf(
            "premium cocoa, melted chocolate, and a hint of vanilla, creating a moist, fudgy center with a crisp, crackly top.,Parmesan cheese, and white wine.",
            "Delicate vanilla and chocolate macarons, featuring a crisp outer shell and a smooth.",
            "Tortilla Chips With Toppins",
            "Tortilla Chips With Toppins"
        )
        for (index in arrayImage.indices) {
            val list = CousinData(
                arrayImage[index],
                arrayName[index],
                arrayRating[index],
                arrayPrice[index],
                arrayDetails[index]
            )
            dessertList.add(list)
        }
        CousinAdapter = CousinAdapter(requireContext(), dessertList)
        binding.recyclerViewCousin.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.VERTICAL, false
        )
        binding.recyclerViewCousin.adapter = CousinAdapter

        CousinAdapter.setOnItemClickLister(object : CousinAdapter.OnItemClickLister {
            override fun OnClickLister(position: Int) {
//        val fragme_snack_details= Snacks_Fragment_deatails()
//      val bundle= Bundle()
//        bundle.putInt("image",arrayImage[position])
//        bundle.putString("name",arrayName[position])
//        bundle.putString("rating",arrayRating[position])
//        bundle.putString("price",arrayPrice[position])
//        bundle.putString("details",arrayDetails[position])
//        fragme_snack_details.arguments=bundle
//        parentFragmentManager.beginTransaction().replace(R.id.fragment_containerSnack,fragme_snack_details).addToBackStack(null).commit()
                val intent = Intent(requireContext(), Snacks_Details_Actvity::class.java)
                intent.putExtra("image", arrayImage[position])
                intent.putExtra("name", arrayName[position])
                intent.putExtra("rating", arrayRating[position])
                intent.putExtra("price", arrayPrice[position])
                intent.putExtra("details", arrayDetails[position])
                startActivity(intent)
            }

        })
    }
}