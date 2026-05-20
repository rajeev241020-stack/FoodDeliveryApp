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

class MenuAdapter(val context: Context,var arrayContact: ArrayList<Menu_data>): RecyclerView.Adapter<MenuAdapter.ViewHolder>() {
    private lateinit var myLister: OnItemClickListener
    var selectedPosition = 0

    interface OnItemClickListener{
        fun OnClickListener(position: Int)
    }
    fun setOnItemClickListener(listener: OnItemClickListener){
        myLister=listener
    }
    inner class ViewHolder(itemView: View,listener: OnItemClickListener): RecyclerView.ViewHolder(itemView){
        val title=itemView.findViewById<TextView>(R.id.menu_name)
        val image=itemView.findViewById<ImageView>(R.id.menu_image)
        val tab_layout=itemView.findViewById<LinearLayout>(R.id.tab_layout_color)

        init {
            itemView.setOnClickListener {
                val position=adapterPosition
                listener.OnClickListener(position)
                       setPosition(position)
                    }

        }

    }
    fun setPosition(position: Int){
        val previousPosition=selectedPosition
        selectedPosition=position
        notifyItemChanged(previousPosition)
        notifyItemChanged(selectedPosition)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.menu_top_layout,parent,false)
        return ViewHolder(view,myLister)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val url=arrayContact[position]
        holder.title.text=url.title
        holder.image.setImageResource(url.img)
            if (position == selectedPosition) {
                holder.tab_layout.setBackgroundColor(
                    ContextCompat.getColor(context, R.color.yellow_f)
                )
            } else {
                holder.tab_layout.setBackgroundColor(
                    ContextCompat.getColor(context, R.color.yellow_name)
                )
            }



    }
    private fun randomColor(): Int{
        return android.graphics.Color.rgb((100..256).random(),(100..256).random(),(100..256).random())
    }

    override fun getItemCount(): Int {
        return arrayContact.size
    }

}