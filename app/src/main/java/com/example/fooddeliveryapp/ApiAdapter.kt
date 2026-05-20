package com.example.fooddeliveryapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.squareup.picasso.Picasso

class ApiAdapter(val context: Context,val arrayContact: List<Product>): RecyclerView.Adapter<ApiAdapter.ViewHolder>() {
    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
      val image=itemView.findViewById<ShapeableImageView>(R.id.snack_image_details)
        val brand=itemView.findViewById<TextView>(R.id.snack_titles)
        val title=itemView.findViewById<TextView>(R.id.title_details)
        val price=itemView.findViewById<TextView>(R.id.snack_price)
        val description=itemView.findViewById<TextView>(R.id.snack_details_content)
        val rating=itemView.findViewById<TextView>(R.id.rating_cousin)
    }

    override fun onBindViewHolder(holder: ViewHolder, postion: Int) {
      val url=arrayContact[postion]
        Picasso.get().load(url.thumbnail).placeholder(R.drawable.ic_launcher_background).into(holder.image)
        holder.brand.text=url.brand
        holder.title.text=url.title
        holder.price.setText("$${url.price}")
        holder.rating.text=url.rating.toString()
        holder.description.text=url.description

    }

    override fun onCreateViewHolder(p0: ViewGroup, position: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.application_programming_interface_api,p0,false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return arrayContact.size
    }
}