package com.example.fooddeliveryapp

import android.content.Context
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.fooddeliveryapp.Fragment.Boarding_1_A
import com.example.fooddeliveryapp.Fragment.Boarding_1_B
import com.example.fooddeliveryapp.Fragment.Fast_Delivery

class ViewPager_Adapter(val context: Context, val lifecycle: Lifecycle, val fragmentManager: FragmentManager,val arrayList: ArrayList<Fragment>):
    FragmentStateAdapter(fragmentManager,lifecycle) {
    override fun createFragment(position: Int): Fragment {
   return   when(position){
       0-> {
           Boarding_1_A()

       }
       1-> {
           Boarding_1_B()
       }
       else ->
       {
           Fast_Delivery()
       }
     }

    }

    override fun getItemCount(): Int {
        return arrayList.size
    }
}