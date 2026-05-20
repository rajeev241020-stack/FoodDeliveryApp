package com.example.fooddeliveryapp

import android.content.Context
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdapterDesserts(val context: Context,val arrayContact: ArrayList<Menu_data>): RecyclerView.Adapter<AdapterDesserts.ViewHolder>() {


    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val title=itemView.findViewById<TextView>(R.id.dollar)
        val image=itemView.findViewById<ImageView>(R.id.image_1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.desserts_layout,parent,false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val url=arrayContact[position]
        holder.title.text=url.title
        holder.image.setImageResource(url.img)
    }

    override fun getItemCount(): Int {
        return arrayContact.size
    }

}
