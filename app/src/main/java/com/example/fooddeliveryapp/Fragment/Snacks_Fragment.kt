package com.example.fooddeliveryapp.Fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.RoomDataBase.SnackApplication
import com.example.fooddeliveryapp.RoomDataBase.SnackRoomAdapter
import com.example.fooddeliveryapp.RoomDataBase.SnackTable
import com.example.fooddeliveryapp.RoomDataBase.SnackViewModel
import com.example.fooddeliveryapp.RoomDataBase.ViewModelFactoryss


import com.example.fooddeliveryapp.Snacks_Details_Actvity
import com.example.fooddeliveryapp.databinding.FragmentSnacksBinding

class Snacks_Fragment : Fragment() {
  private lateinit var binding: FragmentSnacksBinding
    private lateinit var CousinAdapter: SnackRoomAdapter
    private val  viewModel: SnackViewModel by viewModels {
        ViewModelFactoryss((requireActivity().application as SnackApplication).repositoryS)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

       binding= FragmentSnacksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val arrayImage =
            intArrayOf(R.drawable.appetizer, R.drawable.prok, R.drawable.pizza, R.drawable.prok)
        val arrayName = arrayOf("Mexican Appetizer", "Pork Skewer", "Ches Pizza", "Pork Skewer")
        val arrayRating = arrayOf("5,0", "4.7", "3.6", "5.0")
        val arrayPrice = arrayOf("$15.00", "$12.99", "$23.23", "$13.43")
        val arrayDetails = arrayOf(
            "Tortilla Chips With Toppins",
            "Marinated in a rich blend of herbs and spices, then grilled to perfection, served with a side of zesty dipping sauce.",
            "Tortilla Chips With Toppins",
            "Tortilla Chips With Toppins"
        )
        val arrayQuantity=1
        if(viewModel.readData.value.isNullOrEmpty()){
        for (index in arrayImage.indices) {
            val list = SnackTable(
                0,
                arrayImage[index],
                arrayName[index],
                arrayRating[index],
                arrayPrice[index],
                arrayDetails[index],
                arrayQuantity
            )
            viewModel.Insert(list)

        }
        }

//        CousinList.add(CousinData(R.drawable.appetizer,"Mexican Appetizer","5.0","$15.00","Tortilla Chips With Toppins"))
//        CousinList.add(CousinData(R.drawable.prok,"Pork Skewer","4.0","$12.99","Marinated in a rich blend of herbs and spices, then grilled to perfection, served with a side of zesty dipping sauce."))
//        CousinList.add(CousinData(R.drawable.pizza,"Ches Pizza","4.7","$15.00","Tortilla Chips With Toppins"))
//        CousinList.add(CousinData(R.drawable.prok,"Pork Skewer","4.0","$12.99","Marinated in a rich blend of herbs and spices, then grilled to perfection, served with a side of zesty dipping sauce."))

        CousinAdapter = SnackRoomAdapter(requireContext(),OnClick ={holder, url ->

            holder.image_cousin.setImageResource(url.img)
            holder.name_cousin.text=url.name
            holder.rating_cousin.text=url.rating
            holder.price_cousin.text=url.price
            holder.details_cousin.text=url.content
//          val data=url.quantity + 1
//            viewModel.Update(url.id,data)

        })
        CousinAdapter.setItemClickListener(object : SnackRoomAdapter.OnItemClickListener{
            override fun OnClickListener(position: Int) {
                val intent= Intent(requireContext(), Snacks_Details_Actvity::class.java)
                intent.putExtra("image",arrayImage[position])
                intent.putExtra("name",arrayName[position])
                intent.putExtra("rating",arrayRating[position])
                intent.putExtra("price",arrayPrice[position])
                intent.putExtra("details",arrayDetails[position])
                intent.putExtra("increase",arrayQuantity)
                startActivity(intent)
            }
        })

        binding.recyclerViewCousin.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.VERTICAL, false
        )
        binding.recyclerViewCousin.adapter = CousinAdapter

        viewModel.readData.observe(requireActivity(),{notes->

notes.let {
    CousinAdapter.setAdapter(it)
}
        })




    }


}