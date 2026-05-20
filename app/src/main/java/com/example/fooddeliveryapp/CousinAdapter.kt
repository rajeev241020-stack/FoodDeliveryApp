package com.example.fooddeliveryapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CousinAdapter(val context: Context,val arrayContact: ArrayList<CousinData>): RecyclerView.Adapter<CousinAdapter.ViewHolder>() {
   private lateinit var myListen: OnItemClickLister
    interface OnItemClickLister{
        fun OnClickLister(position: Int)
    }
    fun setOnItemClickLister(lister: OnItemClickLister){
        myListen=lister
    }


    inner class ViewHolder(itemView: View,lister: OnItemClickLister): RecyclerView.ViewHolder(itemView){
     val image_cousin=itemView.findViewById<ImageView>(R.id.mexican_appetizer)
        val name_cousin=itemView.findViewById<TextView>(R.id.cousin_name)
        val rating_cousin=itemView.findViewById<TextView>(R.id.rating_cousin)
        val price_cousin=itemView.findViewById<TextView>(R.id.cousin_price)
        val details_cousin=itemView.findViewById<TextView>(R.id.cousin_details)
init {
    itemView.setOnClickListener {
        lister.OnClickLister(adapterPosition)
    }
}

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.layout_snacks_demo,parent,false)
        return ViewHolder(view,myListen)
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