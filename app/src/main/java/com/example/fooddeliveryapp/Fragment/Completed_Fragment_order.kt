package com.example.fooddeliveryapp.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddeliveryapp.OrderAdapter
import com.example.fooddeliveryapp.OrderDB.OrderTable
import com.example.fooddeliveryapp.OrderDB.OrderViewModel
import com.example.fooddeliveryapp.OrderDB.ViewModelFactory
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.RoomDataBase.SnackApplication
import com.example.fooddeliveryapp.databinding.FragmentCompletedOrderBinding


class Completed_Fragment_order : Fragment() {
 private lateinit var binding: FragmentCompletedOrderBinding
 private val viewModel : OrderViewModel by viewModels{
     ViewModelFactory((requireActivity().application as SnackApplication).Repository)
 }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
    binding= FragmentCompletedOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val imageArray=intArrayOf(R.drawable.ice_cream,R.drawable.imag4)
        val titleArray=arrayOf("Strawberry shake","Chicken Burger")
        val priceArray=arrayOf("20.00","23.00")
        for (index in imageArray.indices){
            val itemList= OrderTable(0,imageArray[index],titleArray[index],priceArray[index])
            viewModel.getInsert(itemList)
        }

        val Adpter= OrderAdapter(requireContext(),{ position->
            viewModel.getDelete(position)
        }
        )

       binding.orderRecyclerView.layoutManager= LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)
        binding.orderRecyclerView.adapter=Adpter

        viewModel.readData.observe(viewLifecycleOwner,{ data->
            data.let {
                Adpter.setAdapter(it)
            }
        })
    }

}