package com.example.fooddeliveryapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import com.example.fooddeliveryapp.DataBase.ViewModelFactory
import com.example.fooddeliveryapp.Fragment.Snacks_Fragment
import com.example.fooddeliveryapp.RoomDataBase.SnackApplication
import com.example.fooddeliveryapp.RoomDataBase.SnackTable
import com.example.fooddeliveryapp.RoomDataBase.SnackViewModel
import com.example.fooddeliveryapp.RoomDataBase.ViewModelFactoryss
import com.example.fooddeliveryapp.databinding.ActivitySnacksDetailsActvityBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class Snacks_Details_Actvity : AppCompatActivity() {
    private lateinit var binding: ActivitySnacksDetailsActvityBinding
    private val ViewModelss: SnackViewModel by viewModels {
        ViewModelFactoryss((application as SnackApplication).repositoryS)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySnacksDetailsActvityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val images: Int=intent.getIntExtra("image",R.drawable.image2)
        val names=intent.getStringExtra("name")
        val rating=intent.getStringExtra("rating")
        val prices=intent.getStringExtra("price")
        val details=intent.getStringExtra("details")
        var increase=intent.getIntExtra("increase",1)
        binding.snackImageDetails.setImageResource(images)
       binding.snackTitles.setText(names)
      binding.ratingCousin.setText(rating)
        binding.snackPrice.setText(prices)
    binding.snackDetailsContent.setText(details)
      binding.snackAdd.setOnClickListener {
          increase++
          binding.quantityNumber.text = increase.toString()
           val users = SnackTable(
               0,
               images,
               names.toString(),
               rating.toString(),
               prices.toString(),
               details.toString(),
               increase
           )
           ViewModelss.Insert(users)

      }



        binding.backSnackLayout.setOnClickListener {
          finish()
      }

    }
    private fun getFragment(fragments: Fragment,flag: Int){
        if(flag==0){
            val fragmentManager: FragmentManager=supportFragmentManager
            val fragmentTransaction: FragmentTransaction=fragmentManager.beginTransaction()
            fragmentTransaction.add(R.id.fragment_containers_details,fragments).addToBackStack(null).commit()
        }
    }
}