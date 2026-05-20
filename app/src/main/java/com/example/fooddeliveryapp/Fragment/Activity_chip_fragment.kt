package com.example.fooddeliveryapp.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddeliveryapp.OrderAdapter
import com.example.fooddeliveryapp.OrderDB.OrderTable
import com.example.fooddeliveryapp.OrderDB.OrderViewModel
import com.example.fooddeliveryapp.OrderDB.ViewModelFactory
import com.example.fooddeliveryapp.OrderData
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.RoomDataBase.SnackApplication
import com.example.fooddeliveryapp.databinding.FragmentActivityChipFragmentBinding

class Activity_chip_fragment : Fragment() {
private val viewModel: OrderViewModel by viewModels {
    ViewModelFactory((requireActivity().application as SnackApplication).Repository)
}
private lateinit var binging: FragmentActivityChipFragmentBinding
val lists=arrayListOf<OrderData>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

      binging= FragmentActivityChipFragmentBinding.inflate(inflater, container, false)
        return binging.root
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
        binging.orderRecyclerView.layoutManager= LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)
        binging.orderRecyclerView.adapter=Adpter

        viewModel.readData.observe(viewLifecycleOwner,{ data->
            data.let {
                Adpter.setAdapter(it)
            }
        })



    }



}