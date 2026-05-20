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

class AdapterTop(val context: Context,var arrayContact: ArrayList<Menu_data>): RecyclerView.Adapter<AdapterTop.ViewHolder>() {

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val title = itemView.findViewById<TextView>(R.id.menu_name)
        val image = itemView.findViewById<ImageView>(R.id.menu_image)
        val tab_layout = itemView.findViewById<LinearLayout>(R.id.tab_layout_color)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.menu_top_layout,parent,false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val url=arrayContact[position]
        holder.title.text=url.title
        holder.image.setImageResource(url.img)


    }
    private fun randomColor(): Int{
        return android.graphics.Color.rgb((100..256).random(),(100..256).random(),(100..256).random())
    }

    override fun getItemCount(): Int {
        return arrayContact.size
    }

}