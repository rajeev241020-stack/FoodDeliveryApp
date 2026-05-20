package com.example.fooddeliveryapp

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.credentials.CredentialManager
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddeliveryapp.DataBase.RoomData
import com.example.fooddeliveryapp.Fragment.Best_Seller
import com.example.fooddeliveryapp.Fragment.Cart_fragment
import com.example.fooddeliveryapp.Fragment.Forget_Password
import com.example.fooddeliveryapp.Fragment.Menu_Fragment
import com.example.fooddeliveryapp.Fragment.Notification_Fragment
import com.example.fooddeliveryapp.Fragment.Profile_drawer
import com.example.fooddeliveryapp.Fragment.Recommend_Fragment
import com.example.fooddeliveryapp.Fragment.Sign_In_Fragment
import com.example.fooddeliveryapp.databinding.ActivityHomeBinding
import com.google.android.material.navigation.NavigationBarView
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class Home_Activity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private lateinit var Adapter: AdapterTop
    private lateinit var Adapters: AdapterDesserts
    private lateinit var OfferAdapter: OfferAdapter
    private lateinit var RecommendAdapter: RecommendAdapter
    private lateinit var Auth: FirebaseAuth
    private lateinit var Credential: CredentialManager
    private lateinit var listViews: Profile_drawer
    val list=arrayListOf<Menu_data>()
    val itemList=arrayListOf<Menu_data>()
    val offerList=arrayListOf<Menu_data>()
    val recommendList=arrayListOf<RoomData>()
    val ListS=arrayListOf<Menu_data>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initialization()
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
            this@Home_Activity,
            LinearLayoutManager.HORIZONTAL, false
        )
        Adapter = AdapterTop(this@Home_Activity, list)
        binding.recyclerViewMenuItem.adapter = Adapter


        val imagesArrayList = arrayOf(
            R.drawable.q1,
            R.drawable.image2,
            R.drawable.image3,
            R.drawable.imag4,
            R.drawable.image3,
            R.drawable.imag4
        )
        val titlesArrayList = arrayOf("$103.0", "$34.0", "$50", "$12.99", "$34.56", "$45.67")

        for (index in imagesArrayList.indices) {
            val item = Menu_data(imagesArrayList[index], titlesArrayList[index])
            itemList.add(item)
        }
        binding.recyclerDesserts.layoutManager = LinearLayoutManager(
            this@Home_Activity,
            LinearLayoutManager.HORIZONTAL, false
        )
        Adapters = AdapterDesserts(this@Home_Activity, itemList)
        binding.recyclerDesserts.adapter = Adapters

        val images_pizzaArrayList = arrayOf(
            R.drawable.pizza,
            R.drawable.q1,
            R.drawable.image2,
            R.drawable.image3,
            R.drawable.imag4,
            R.drawable.image3,
            R.drawable.imag4
        )
        val OfferArrayList =
            arrayOf("30% OFF", "20% OFF", "50% OFF", "10% OFF", "50% OFF", "200% OFF", "100% OFF")
        for (index in images_pizzaArrayList.indices) {
            val item = Menu_data(images_pizzaArrayList[index], OfferArrayList[index])
            offerList.add(item)
        }

        binding.offerRecycler.layoutManager = LinearLayoutManager(
            this@Home_Activity,
            LinearLayoutManager.HORIZONTAL, false
        )
        OfferAdapter = OfferAdapter(this@Home_Activity, offerList)
        binding.offerRecycler.adapter = OfferAdapter

        val recommendImage = arrayOf(
            R.drawable.pizzaaaa,
            R.drawable.momo,
            R.drawable.image3,
            R.drawable.imag4,
            R.drawable.image3,
            R.drawable.imag4
        )
        val recommendAmount = arrayOf("$10.0", "$25.0", "$50", "$12.99", "$34.56", "$45.67")
    val recommendName=arrayOf("Volcano Pizza","Fried Momo","Suse","Ice Cream","Suse fried","Momo")
        for (index in recommendImage.indices) {
            val item = RoomData(recommendImage[index], recommendAmount[index],recommendName[index])

            recommendList.add(item)
        }
        binding.recommendRecycler.layoutManager = LinearLayoutManager(
            this@Home_Activity,
            LinearLayoutManager.HORIZONTAL, false
        )
        RecommendAdapter = RecommendAdapter(this@Home_Activity, recommendList)
        binding.recommendRecycler.adapter = RecommendAdapter
        RecommendAdapter.setOnItemClikLister(object : RecommendAdapter.OnItemClickListener{
            override fun OnItemClickListener(position: Int) {
                val frag= Cart_fragment()
                val bundle= Bundle()
                bundle.putInt("images",recommendImage[position])
                bundle.putString("price",recommendAmount[position])
                bundle.putString("name",recommendName[position])
                frag.arguments=bundle
                supportFragmentManager.beginTransaction()
                    .replace(R.id.sign_up_container, frag)
                    .addToBackStack(null)
                    .commit()

                binding.signUpContainer.visibility = View.VISIBLE
                binding.main.openDrawer(GravityCompat.END)

            }
        })
        binding.bottomMenuList.setOnItemSelectedListener { tab ->
            when (tab.itemId) {
                R.id.menu -> {
                    val menuFragment = Menu_Fragment()
                    val fragmentManager: FragmentManager = supportFragmentManager
                    val fragmentTransaction: FragmentTransaction =
                        fragmentManager.beginTransaction()
                    fragmentTransaction.replace(R.id.home_fragment_container, menuFragment)
                        .addToBackStack(null)
                    fragmentTransaction.commit()
                }
                  R.id.home->{
                      startActivity(Intent(this@Home_Activity, Home_Activity::class.java))
                }
                R.id.help->{
                    startActivity(Intent(this@Home_Activity, MainActivity2::class.java))
                }
                R.id.like->{
                    val order= My_Order()
                    val fragmentManager: FragmentManager = supportFragmentManager
                    val fragmentTransaction: FragmentTransaction =
                        fragmentManager.beginTransaction()
                    fragmentTransaction.replace(R.id.home_fragment_container,order)
                        .addToBackStack(null)
                    fragmentTransaction.commit()
                }
            }
            true
        }
binding.backForewords.setOnClickListener {
    val fragmentManager: FragmentManager = supportFragmentManager
    val fragmentTransaction: FragmentTransaction =
        fragmentManager.beginTransaction()
    fragmentTransaction.replace(R.id.home_fragment_container, Best_Seller())
        .addToBackStack(null)
    fragmentTransaction.commit()
}
        binding.viewAll.setOnClickListener {
            val fragmentManager: FragmentManager = supportFragmentManager
            val fragmentTransaction: FragmentTransaction =
                fragmentManager.beginTransaction()
            fragmentTransaction.replace(R.id.home_fragment_container, Best_Seller())
                .addToBackStack(null)
            fragmentTransaction.commit()
        }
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
        binding.recommendButton.setOnClickListener {
            val fragmentManager: FragmentManager = supportFragmentManager
            val fragmentTransaction: FragmentTransaction =
                fragmentManager.beginTransaction()
            fragmentTransaction.replace(R.id.home_fragment_container, Recommend_Fragment())
                .addToBackStack(null)
            fragmentTransaction.commit()
        }
        onBackPressedDispatcher.addCallback(object : OnBackPressedCallback(true){
            override fun handleOnBackPressed() {
                if(supportFragmentManager.backStackEntryCount>0){
                    supportFragmentManager.popBackStack()
                }
                else{
                   finish()
                }
            }
        })

    }
    private fun initialization(){
        Auth= Firebase.auth
        Credential= CredentialManager.create(this@Home_Activity)
    }


}