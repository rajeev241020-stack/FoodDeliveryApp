package com.example.fooddeliveryapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fooddeliveryapp.DataBase.RoomData


class RecommendAdapter(val context: Context,var arrayContact: ArrayList<RoomData>): RecyclerView.Adapter<RecommendAdapter.ViewHolder>() {
private lateinit var myListener: OnItemClickListener
        interface OnItemClickListener{
            fun OnItemClickListener(position: Int)
        }
        fun setOnItemClikLister(listener: OnItemClickListener){
            myListener=listener
        }
        inner class ViewHolder(itemView: View,listener: OnItemClickListener): RecyclerView.ViewHolder(itemView){
            val title=itemView.findViewById<TextView>(R.id.amount)
            val image=itemView.findViewById<ImageView>(R.id.pizza_image10)
            init {
                itemView.setOnClickListener {
                    listener.OnItemClickListener(adapterPosition)
                }
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view= LayoutInflater.from(context).inflate(R.layout.recommed_layout,parent,false)
            return ViewHolder(view,myListener)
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
