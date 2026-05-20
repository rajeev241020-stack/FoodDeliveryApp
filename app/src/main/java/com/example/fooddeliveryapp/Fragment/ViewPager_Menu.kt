package com.example.fooddeliveryapp.Fragment

import android.content.Context
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPager_Menu(val content: Context,val fragmentManager: FragmentManager, val lifecycle: Lifecycle, val arrayFragment: ArrayList<Fragment>):
    FragmentStateAdapter(fragmentManager, lifecycle){
    override fun createFragment(position: Int): Fragment {
        return when(position){
            0->{
                Snacks_Fragment()
            }
            1->{
                Meal_Fragment()
            }
            2->{
                Vegan_Fragment()
            }
            3->{
                Dessert_Fragment()
            }
            else->{
                Drinks_Fragment()
            }
        }
    }

    override fun getItemCount(): Int {
        return arrayFragment.size
    }
}