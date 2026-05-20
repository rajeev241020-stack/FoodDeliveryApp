package com.example.fooddeliveryapp.DataBase

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.example.fooddeliveryapp.Menu_data
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.RecommendAdapter

class RoomAdapter(val context: Context,val delete:(Int)-> Unit): RecyclerView.Adapter<RoomAdapter.ViewHolder>(){
    private var arrayContact: List<RoomTable> = emptyList()

        inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
            val title=itemView.findViewById<TextView>(R.id.hello)
            val image=itemView.findViewById<TextView>(R.id.number)
            val main=itemView.findViewById<LinearLayout>(R.id.main)
            val button=itemView.findViewById<ImageButton>(R.id.delete)

            init {
                itemView.setOnClickListener {
                    button.setOnClickListener {
                        val position3 = adapterPosition
                        if (position3 != RecyclerView.NO_POSITION) {
                            delete(position3)
                           title.visibility= View.VISIBLE
                            image.visibility= View.VISIBLE
                            button.visibility= View.GONE
                            main.setBackgroundColor(ContextCompat.getColor(context,R.color.orange_f))
                        }
                    }
                }
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view= LayoutInflater.from(context).inflate(R.layout.room_layout,parent,false)
            return ViewHolder(view)
        }
        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val url=arrayContact[position]

            holder.title.text=url.name
            holder.image.text=url.price
           holder.main.setOnLongClickListener {
               holder.title.visibility= View.GONE
               holder.image.visibility= View.GONE
               holder.button.visibility= View.VISIBLE
               holder.main.setBackgroundColor(ContextCompat.getColor(context,android.R.color.holo_red_dark))
               true
           }


        }
    fun getAdapter(list:List<RoomTable>){
        this.arrayContact=list
        notifyDataSetChanged()
    }
        override fun getItemCount(): Int {
            return arrayContact.size
        }

    }
