package com.example.fooddeliveryapp.Fragment

import android.icu.text.Transliterator
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.example.fooddeliveryapp.AdapterTop
import com.example.fooddeliveryapp.MenuAdapter
import com.example.fooddeliveryapp.Menu_data
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.ViewPager_Adapter
import com.example.fooddeliveryapp.databinding.FragmentMenuBinding


class Menu_Fragment : Fragment() {

private lateinit var binding: FragmentMenuBinding
    val fragmentList=arrayListOf<Fragment>()
    private lateinit var viewpager: ViewPager_Menu
    val list=arrayListOf<Menu_data>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
binding= FragmentMenuBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.person.setOnClickListener {
            parentFragmentManager.beginTransaction().replace(R.id.sign_up_container,
                Profile_drawer()).addToBackStack(null).commit()
            binding.main.openDrawer(GravityCompat.END)


        }
        binding.notification.setOnClickListener {
            parentFragmentManager.beginTransaction().replace(R.id.sign_up_container,
                Notification_Fragment()).addToBackStack(null).commit()
            binding.main.openDrawer(GravityCompat.END)

        }
        binding.cart.setOnClickListener {
            parentFragmentManager.beginTransaction().replace(R.id.sign_up_container,
                Cart_fragment()).addToBackStack(null).commit()
            binding.main.openDrawer(GravityCompat.END)

        }

        val imageArrayList = arrayOf(
            R.drawable.snacks,
            R.drawable.meals,
            R.drawable.vegan,
            R.drawable.desserts,
            R.drawable.drinks
        )
        val titleArrayList = arrayOf("Snacks", "Meal", "Vegan", "Dessert", "Drinks")

        for (index in imageArrayList.indices) {
            val item = Menu_data(imageArrayList[index], titleArrayList[index])
            list.add(item)
        }
binding.recyclerViewMenuItem.layoutManager= LinearLayoutManager(requireContext(),
    LinearLayoutManager.HORIZONTAL,false)
        val Adapter= MenuAdapter(requireContext(),list)
        binding.recyclerViewMenuItem.adapter = Adapter
        parentFragmentManager.beginTransaction().replace(R.id.snack_fragmentContainer,
            Snacks_Fragment()).addToBackStack(null).commit()
      Adapter.setOnItemClickListener(object : MenuAdapter.OnItemClickListener{
          override fun OnClickListener(position: Int) {
              binding.viewpagerMenu.currentItem=position
          }
      })
        fragmentList.add(Snacks_Fragment())
        fragmentList.add(Meal_Fragment())
        fragmentList.add(Vegan_Fragment())
        fragmentList.add(Dessert_Fragment())
        fragmentList.add(Drinks_Fragment())

       viewpager= ViewPager_Menu(requireContext(),parentFragmentManager,viewLifecycleOwner.lifecycle,fragmentList)
        binding.viewpagerMenu.adapter=viewpager
binding.viewpagerMenu.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback(){
    override fun onPageScrollStateChanged(state: Int) {

    }

    override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {

    }

    override fun onPageSelected(position: Int) {
     Adapter.setPosition(position)
    }
})
    }
}