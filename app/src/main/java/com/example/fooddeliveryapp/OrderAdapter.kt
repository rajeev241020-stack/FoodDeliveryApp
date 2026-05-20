package com.example.fooddeliveryapp


import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.fooddeliveryapp.OrderDB.OrderTable

class OrderAdapter(val context: Context,val delete:(Int)-> Unit): RecyclerView.Adapter<OrderAdapter.ViewHolder>() {
private var arrayContact: List<OrderTable> =emptyList()

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val title=itemView.findViewById<TextView>(R.id.order_name)
        val card=itemView.findViewById<ConstraintLayout>(R.id.card_layout)
        val price=itemView.findViewById<TextView>(R.id.order_prices)
        val cancel=itemView.findViewById<AppCompatButton>(R.id.cancel_order)
        val track=itemView.findViewById<AppCompatButton>(R.id.track_order)
        val time=itemView.findViewById<LinearLayout>(R.id.date_time)
        val items=itemView.findViewById<LinearLayout>(R.id.item_number)
        val delete=itemView.findViewById<ImageButton>(R.id.delete_button)
        val image=itemView.findViewById<ImageView>(R.id.oreder_image)
        val line=itemView.findViewById<View>(R.id.line)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.order_layout,parent,false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val url=arrayContact[position]
        holder.title.text=url.title
        holder.price.text="$${url.price}"
        holder.image.setImageResource(url.img)
        holder.card.setOnLongClickListener {
            holder.card.setBackgroundColor(ContextCompat.getColor(context,R.color.red))
            holder.image.visibility= View.GONE
            holder.title.visibility= View.GONE
            holder.price.visibility= View.GONE
            holder.items.visibility= View.GONE
            holder.delete.visibility= View.VISIBLE
            holder.time.visibility= View.GONE
            holder.cancel.visibility= View.GONE
            holder.track.visibility= View.GONE
            holder.line.visibility=View.GONE
            true
        }
        holder.delete.setOnClickListener {
            val postions=holder.adapterPosition
            if(postions!= RecyclerView.NO_POSITION) {
                holder.card.setBackgroundColor(ContextCompat.getColor(context,R.color.white))
                holder.image.visibility= View.VISIBLE
                holder.title.visibility= View.VISIBLE
                holder.price.visibility= View.VISIBLE
                holder.items.visibility= View.VISIBLE
                holder.delete.visibility= View.GONE
                holder.time.visibility= View.VISIBLE
                holder.cancel.visibility= View.VISIBLE
                holder.track.visibility= View.VISIBLE
                holder.line.visibility=View.VISIBLE
                delete(url.id)
            }
        }

    }
    fun setAdapter(list: List<OrderTable>){
        this.arrayContact=list
        notifyDataSetChanged()
    }
    override fun getItemCount(): Int {
        return arrayContact.size
    }

}