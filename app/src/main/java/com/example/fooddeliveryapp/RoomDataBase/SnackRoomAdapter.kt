package com.example.fooddeliveryapp.RoomDataBase

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fooddeliveryapp.CousinAdapter
import com.example.fooddeliveryapp.R
import com.google.android.play.core.integrity.v
import kotlinx.coroutines.flow.callbackFlow

class SnackRoomAdapter(val context: Context,val OnClick:(ViewHolder, SnackTable)->Unit): RecyclerView.Adapter<SnackRoomAdapter.ViewHolder>() {
    private lateinit var myLister: OnItemClickListener
    interface  OnItemClickListener{
        fun OnClickListener(position: Int)
    }
    fun setItemClickListener(listener: OnItemClickListener)
    {
        myLister=listener
    }
    private var arrayContact: List<SnackTable> =emptyList()
    inner class ViewHolder(itemView: View,listener: OnItemClickListener): RecyclerView.ViewHolder(itemView) {
        val image_cousin = itemView.findViewById<ImageView>(R.id.mexican_appetizer)
        val name_cousin = itemView.findViewById<TextView>(R.id.cousin_name)
        val rating_cousin = itemView.findViewById<TextView>(R.id.rating_cousin)
        val price_cousin = itemView.findViewById<TextView>(R.id.cousin_price)
        val details_cousin = itemView.findViewById<TextView>(R.id.cousin_details)
val click=itemView.findViewById<LinearLayout>(R.id.click)
        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    listener.OnClickListener(position)
                }
            }
        }
    }
val CallBack:((Int, SnackTable)->View)?=null
    override fun onBindViewHolder(holder: ViewHolder, p1: Int) {
        val url=arrayContact[p1]
     OnClick(holder,url)
//        val url=arrayContact[p1]
//        holder.image_cousin.setImageResource(url.img)
//        holder.name_cousin.text=url.name
//        holder.rating_cousin.text=url.rating
//        holder.price_cousin.text=url.price
//        holder.details_cousin.text=url.content
    }

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.layout_snacks_demo,p0,false)
        return ViewHolder(view,myLister)
    }
    fun setAdapter(list: List<SnackTable>){
        this.arrayContact=list
        notifyDataSetChanged()
    }
    override fun getItemCount(): Int {
        return arrayContact.size
    }
}