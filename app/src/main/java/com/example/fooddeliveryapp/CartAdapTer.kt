package com.example.fooddeliveryapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.example.fooddeliveryapp.DataBase.RoomData
import com.example.fooddeliveryapp.DataBase.RoomTable
import com.google.android.material.imageview.ShapeableImageView


class CartAdapTer(val context: Context, val delete:( Int)-> Unit, val CallBack:(RoomTable, ViewHolder)-> Unit): RecyclerView.Adapter<CartAdapTer.ViewHolder>() {
private  var arrayContact: List<RoomTable> =emptyList()
        inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
            val title=itemView.findViewById<TextView>(R.id.ice_cream_flavor)
            val image=itemView.findViewById<ShapeableImageView>(R.id.image_product)
            val price=itemView.findViewById<TextView>(R.id.product_price)
            val date=itemView.findViewById<TextView>(R.id.date_order)
            val time=itemView.findViewById<TextView>(R.id.time_order)
            val quantity=itemView.findViewById<TextView>(R.id.quantity)
            val card=itemView.findViewById<ConstraintLayout>(R.id.cart_card_item)
            val decrease_image=itemView.findViewById<LinearLayout>(R.id.layout_decreases)
            val increase_image=itemView.findViewById<LinearLayout>(R.id.layout_increase)
            val delete_Button=itemView.findViewById<ImageButton>(R.id.delete_card)
              val line=itemView.findViewById<View>(R.id.cart_line)
//            init {
//                itemView.setOnClickListener {
//                    card.setOnClickListener {
//                    val positions=adapterPosition
//                    if(positions!= RecyclerView.NO_POSITION) {
//                        delete(positions)
//                        title.visibility= View.VISIBLE
//                        price.visibility= View.VISIBLE
//                        image.visibility= View.VISIBLE
//                        delete_Button.visibility= View.GONE
//                       date.visibility = View.VISIBLE
//                        quantity.visibility = View.VISIBLE
//                        title.visibility = View.VISIBLE
//                       decrease_image.visibility = View.VISIBLE
//                      increase_image.visibility = View.VISIBLE
//                        time.visibility = View.VISIBLE
//                       line.visibility = View.VISIBLE
//                        card.setBackgroundColor(ContextCompat.getColor(context,R.color.app_orange))
//                    }
//                    }
//                }
//            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view= LayoutInflater.from(context).inflate(R.layout.cart_product,parent,false)
            return ViewHolder(view)
        }
        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val data = arrayContact[position]
            CallBack.invoke(data, holder)
            holder.title.setText(data.name)
            holder.price.setText(data.price)
            holder.image.setImageResource(data.img)
            holder.quantity.setText(data.quantity.toString())
            holder.card.setOnLongClickListener {
                context.let { it1 -> holder.card.setBackgroundColor(ContextCompat.getColor(it1,R.color.red)) }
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

            holder.delete_Button.setOnClickListener {
                val positions=holder.adapterPosition
                if(positions!= RecyclerView.NO_POSITION) {
                    delete(positions)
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
                    holder.card.setBackgroundColor(ContextCompat.getColor(context,R.color.app_orange))
                }
            }
        }


    fun getAdapter(list: List<RoomTable>){
        this.arrayContact=list
        notifyDataSetChanged()
    }

        override fun getItemCount(): Int {
            return arrayContact.size
        }


    }
