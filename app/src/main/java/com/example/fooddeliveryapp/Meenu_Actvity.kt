package com.example.fooddeliveryapp

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.credentials.CredentialManager
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddeliveryapp.Fragment.Cart_fragment
import com.example.fooddeliveryapp.Fragment.Menu_Fragment
import com.example.fooddeliveryapp.Fragment.Notification_Fragment
import com.example.fooddeliveryapp.Fragment.Profile_drawer
import com.example.fooddeliveryapp.databinding.ActivityHomeBinding
import com.example.fooddeliveryapp.databinding.ActivityMeenuActvityBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class Meenu_Actvity : AppCompatActivity() {

    private lateinit var Adapter: AdapterTop
    private lateinit var Adapters: AdapterDesserts
    private lateinit var OfferAdapter: OfferAdapter
    private lateinit var RecommendAdapter: RecommendAdapter
    private lateinit var Auth: FirebaseAuth
    private lateinit var Credential: CredentialManager
    private lateinit var listViews: Profile_drawer
    private lateinit var binding: ActivityMeenuActvityBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMeenuActvityBinding.inflate(layoutInflater)
        setContentView(binding.root)
       initialization()

            val list=arrayListOf<Menu_data>()
            val itemList=arrayListOf<Menu_data>()
            val offerList=arrayListOf<Menu_data>()
            val recommendList=arrayListOf<Menu_data>()
            val ListS=arrayListOf<Menu_data>()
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
                binding.recyclerViewMenuItem.layoutManager = LinearLayoutManager(
                    this@Meenu_Actvity,
                    LinearLayoutManager.HORIZONTAL, false
                )
                Adapter = AdapterTop(this@Meenu_Actvity, list)
                binding.recyclerViewMenuItem.adapter = Adapter



                binding.signUpContainer.visibility= View.VISIBLE
                supportFragmentManager.beginTransaction().replace(R.id.sign_up_container,
                    Profile_drawer()).addToBackStack(null).commit()
                binding.person.setOnClickListener {
                    binding.signUpContainer.visibility= View.VISIBLE
                    supportFragmentManager.beginTransaction().replace(R.id.sign_up_container,
                        Profile_drawer()).addToBackStack(null).commit()
                    binding.main.openDrawer(GravityCompat.END)

                }
                binding.notification.setOnClickListener {
                    binding.signUpContainer.visibility= View.VISIBLE
                    supportFragmentManager.beginTransaction().replace(R.id.sign_up_container,
                        Notification_Fragment()).addToBackStack(null).commit()
                    binding.main.openDrawer(GravityCompat.END)
                }
                binding.cart.setOnClickListener {
                    binding.signUpContainer.visibility=View.VISIBLE
                    supportFragmentManager.beginTransaction().replace(R.id.sign_up_container,
                        Cart_fragment()).addToBackStack(null).commit()
                    binding.main.openDrawer(GravityCompat.END)
                }

            }
            private fun initialization(){
                Auth= Firebase.auth
                Credential= CredentialManager.create(this@Meenu_Actvity)

            }



}