package com.example.fooddeliveryapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.fooddeliveryapp.Fragment.Activity_chip_fragment
import com.example.fooddeliveryapp.Fragment.Completed_Fragment_order
import com.example.fooddeliveryapp.databinding.FragmentMyOrderBinding
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class My_Order : Fragment() {
private lateinit var binding: FragmentMyOrderBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
binding= FragmentMyOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.chip.setOnCheckedStateChangeListener(object : ChipGroup.OnCheckedStateChangeListener{
            override fun onCheckedChanged(p0: ChipGroup, p1: List<Int?>) {
                if(p1.isNotEmpty()){
                    val isChecked=p1[0]
                    val chips=binding.chip.findViewById<Chip>(isChecked!!)
                    if(chips!=null){
                        Toast.makeText(requireContext(),chips.text.toString(), Toast.LENGTH_LONG).show()
                    }
                    when(isChecked){
                        R.id.activity_chip->{
                            binding.lineOrder.visibility= View.VISIBLE
                            binding.emptyPage.visibility= View.GONE
                            binding.textOrder.visibility= View.GONE
                        parentFragmentManager.beginTransaction().replace(R.id.fragment_containers_details,
                            Activity_chip_fragment()).addToBackStack(null).commit()
                        }
                        R.id.completed_chip->{
                            binding.lineOrder.visibility= View.VISIBLE
                            binding.emptyPage.visibility= View.GONE
                            binding.textOrder.visibility= View.GONE
                            parentFragmentManager.beginTransaction().replace(R.id.fragment_containers_details,
                                Completed_Fragment_order()
                            ).addToBackStack(null).commit()
                        }

                    }

                }
            }

        })
    }

}