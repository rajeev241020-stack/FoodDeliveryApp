package com.example.fooddeliveryapp.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.fooddeliveryapp.Menu_data
import com.example.fooddeliveryapp.NotificationAdapter
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.databinding.FragmentNotification1Binding
import com.example.fooddeliveryapp.databinding.FragmentNotificationBinding

class Notification_Fragment : Fragment() {
    private lateinit var binding: FragmentNotificationBinding
    val ListS=arrayListOf<Menu_data>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

binding= FragmentNotificationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ListS.add(Menu_data(R.drawable.cookware, "We have added \n" +
                "a product you might like."))
        ListS.add(Menu_data(R.drawable.food_list, "One of your favorite is on promotion."))
        ListS.add(Menu_data(R.drawable.order, "Your order has been delivered"))
        ListS.add(Menu_data(
            R.drawable.deliver_boy, "The delivery is \n" +
                "on his way"))
       val Adapter= NotificationAdapter(requireContext(),ListS)
        binding.notificationList.adapter=Adapter
    }

}