package com.example.fooddeliveryapp


import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.graphics.toColor
import androidx.recyclerview.widget.RecyclerView

class BestSellerAdapter(val context: Context,var arrayContact: ArrayList<CousinData>): RecyclerView.Adapter<BestSellerAdapter.ViewHolder>() {
        inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
            val image_cousin=itemView.findViewById<ImageView>(R.id.image_best_seller)
            val name_cousin=itemView.findViewById<TextView>(R.id.name_best_seller)
            val rating_cousin=itemView.findViewById<TextView>(R.id.rating_best_seller)
            val price_cousin=itemView.findViewById<TextView>(R.id.best_seller_price)
            val details_cousin=itemView.findViewById<TextView>(R.id.context_best_seller)


        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view= LayoutInflater.from(context).inflate(R.layout.layout_beast_seller,parent,false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val url=arrayContact[position]
            holder.image_cousin.setImageResource(url.img)
            holder.name_cousin.text=url.name
            holder.rating_cousin.text=url.rating
            holder.price_cousin.text=url.price
            holder.details_cousin.text=url.details
        }

        override fun getItemCount(): Int {
            return arrayContact.size
        }
    }

