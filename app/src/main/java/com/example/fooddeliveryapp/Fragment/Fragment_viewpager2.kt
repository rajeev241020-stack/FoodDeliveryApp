package com.example.fooddeliveryapp.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Adapter
import androidx.viewpager2.widget.ViewPager2
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.ViewPager_Adapter
import com.example.fooddeliveryapp.databinding.FragmentViewpager2Binding

class Fragment_viewpager2 : Fragment() {
  val list=arrayListOf<Fragment>()
    private lateinit var binding: FragmentViewpager2Binding
    private lateinit var Adapter: ViewPager_Adapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

    binding= FragmentViewpager2Binding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    list.add(Boarding_1_A())
    list.add(Boarding_1_B())
    list.add(Fast_Delivery())
     Adapter= ViewPager_Adapter(requireActivity(),lifecycle,childFragmentManager,list)
    binding.viewPager2.adapter=Adapter
    binding.viewPager2.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback(){
        override fun onPageScrollStateChanged(state: Int) {

        }

        override fun onPageScrolled(
            position: Int,
            positionOffset: Float,
            positionOffsetPixels: Int
        ) {

        }

        override fun onPageSelected(position: Int) {
            super.onPageSelected(position)
            binding.viewPager2.currentItem=2
            binding.viewPager2.getChildAt(position)
        }
    })



}

}