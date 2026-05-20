package com.example.fooddeliveryapp.Fragment

import android.app.Application
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.VIEW_MODEL_STORE_OWNER_KEY
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.example.fooddeliveryapp.CartAdapTer
import com.example.fooddeliveryapp.DataBase.RoomApplication
import com.example.fooddeliveryapp.DataBase.RoomData
import com.example.fooddeliveryapp.DataBase.RoomTable
import com.example.fooddeliveryapp.DataBase.ViewModelFactory
import com.example.fooddeliveryapp.DataBase.ViewModels
import com.example.fooddeliveryapp.Home_Activity
import com.example.fooddeliveryapp.Menu_data
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.RoomDataBase.SnackApplication
import com.example.fooddeliveryapp.databinding.FragmentCartFragmentBinding


class Cart_fragment : Fragment() {
  private lateinit var binding: FragmentCartFragmentBinding
    private val  viewModel: ViewModels by viewModels {
        ViewModelFactory((requireActivity().application as SnackApplication).repositorySSSS)
    }
    private lateinit var Adapter: CartAdapTer
    private lateinit var user: RoomTable
val list=arrayListOf< RoomData >()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding= FragmentCartFragmentBinding.inflate(inflater, container, false)
        return  binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val data=arguments
        val images=data?.getInt("images")
        val name=data?.getString("name")
        val price=data?.getString("price")

        if(images!=null && name!=null && price!=null) {
            list.add(RoomData(images, name,price))
           user= RoomTable(img = images, name = name, price = price)
            viewModel.Add(user)
        }
        val recommendImage = arrayOf(
            R.drawable.ice_cream,
            R.drawable.brockli,
            R.drawable.image3,
            R.drawable.imag4,
            R.drawable.image3,
            R.drawable.imag4
        )
        val recommendName = arrayOf("Strawberry \n" +
                "Shake", "Broccoli Lasagna", "Strawberry \n" + "Shake", "Broccoli Lasagna", "Momo", "Ice")
      val recommendPrice=arrayOf("$56.0","$78.0","$12.0","$6.0","$7.0","$2.0")
   for (index in recommendImage.indices){
      val hell= RoomData(recommendImage[index],recommendName[index],recommendPrice[index])
       list.add(hell)
   }
        binding.addProductList.layoutManager= LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)
        Adapter= CartAdapTer(requireContext(),{position->
            val call=viewModel.readData.value?.get(position)
            call.let { id->
                viewModel.Delete(id!!.id)
            }
        }, { data, holder ->

            holder.title.setText(data.name)
            holder.price.setText(data.price)
            holder.image.setImageResource(data.img)
            holder.quantity.setText(data.quantity.toString())
            holder.card.setOnLongClickListener {
                context?.let { it1 -> holder.card.setBackgroundColor(ContextCompat.getColor(it1,R.color.red)) }
                holder.delete_Button.visibility = View.VISIBLE
                holder.image.visibility = View.GONE
                holder.price.visibility = View.GONE
                holder.date.visibility = View.GONE
                holder.quantity.visibility = View.GONE
                holder.title.visibility = View.GONE
                holder.decrease_image.visibility = View.GONE
                holder.increase_image.visibility = View.GONE
                holder.time.visibility = View.GONE
                holder.line.visibility = View.GONE
                true
            }
            holder.increase_image.setOnClickListener {
                val Data=data.quantity + 1

                    viewModel.Update(data.id,Data)
            }
            holder.decrease_image.setOnClickListener {
                if(data.quantity > 1){
                    val Data= data.quantity -1
                    viewModel.Update(data.id,Data)
                }
                else{
                    viewModel.Delete(id)
                }
            }
            holder.delete_Button.setOnClickListener {
                val positions=holder.adapterPosition
                if(positions!= RecyclerView.NO_POSITION) {
                   // delete()
                    holder.title.visibility= View.VISIBLE
                    holder.price.visibility= View.VISIBLE
                    holder.image.visibility= View.VISIBLE
                    holder.delete_Button.visibility= View.GONE
                    holder.date.visibility = View.VISIBLE
                    holder.quantity.visibility = View.VISIBLE
                    holder.title.visibility = View.VISIBLE
                    holder.decrease_image.visibility = View.VISIBLE
                    holder. increase_image.visibility = View.VISIBLE
                    holder.time.visibility = View.VISIBLE
                    holder.line.visibility = View.VISIBLE
                    holder.card.setBackgroundColor(ContextCompat.getColor(requireActivity(),R.color.app_orange))
                }
            }
        })
        binding.addProductList.adapter=Adapter

        binding.addProductCart.setOnClickListener {
            startActivity(Intent(requireContext(), Home_Activity::class.java))
        }
        viewModel.readData.observe(viewLifecycleOwner,{notes->
            notes.let {
                Adapter.getAdapter(it)
                if(it.isEmpty()){
                    binding.addProductCart.visibility= View.VISIBLE
                    binding.wantToAdd.visibility= View.VISIBLE
                    binding.cartEmpty.visibility=View.VISIBLE
                    binding.billRecept.billLayout.visibility= View.GONE
                }
                else{
                    binding.addProductCart.visibility= View.GONE
                    binding.wantToAdd.visibility= View.GONE
                    binding.cartEmpty.visibility=View.GONE
                    binding.billRecept.billLayout.visibility= View.VISIBLE
                }
            }
        })


    }
    private fun delete(){
        if(list.isEmpty()){
            binding.addProductCart.visibility= View.VISIBLE
            binding.wantToAdd.visibility= View.VISIBLE
            binding.cartEmpty.visibility=View.VISIBLE
            binding.billRecept.billLayout.visibility= View.GONE
        }
        else{
            binding.addProductCart.visibility= View.GONE
            binding.wantToAdd.visibility= View.GONE
            binding.cartEmpty.visibility=View.GONE
            binding.billRecept.billLayout.visibility= View.VISIBLE
        }
    }

}